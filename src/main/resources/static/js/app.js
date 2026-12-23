function criarTransferenciaVazia() {
    return {
        contaOrigem: '',
        contaDestino: '',
        valor: null,
        dataTransferencia: ''
    }
}

const app = Vue.createApp({

    data() {
        return {
            titulo: 'Sistema de Transferências',
            subtitulo: 'Agendamento e consulta de transferências financeiras',
            mensagem: '',
            erro: false,
            enviando: false,
            extrato: [],
            paginaAtual: 0,
            totalPaginas: 0,
            consultaExtrato: null,
            carregandoExtrato: false,
            erroExtrato: '',
            transferencia: criarTransferenciaVazia()
        }
    },
    mounted() {
        this.consultarExtrato()
    },
    methods: {
        notificar(mensagem, erro = false) {
            this.mensagem = mensagem
            this.erro = erro
            this.$nextTick(() => {
                const elemento = this.$refs.notificacao
                bootstrap.Toast.getInstance(elemento)?.dispose()
                new bootstrap.Toast(elemento, { delay: 3000 }).show()
            })
        },

        async agendarTransferencia() {
            if (this.enviando) {
                return
            }

            try {
                this.enviando = true
                const response = await fetch('/api/transferencias', {
                    method: 'POST',
                    headers: {
                        'Content-Type': 'application/json'
                    },
                    body: JSON.stringify(this.transferencia)
                })

                const dados = await response.json()

                if (response.ok) {
                    this.notificar('Transferência agendada com sucesso!')

                    this.limparFormulario()
                    await this.consultarExtrato()

                } else {
                    this.notificar(dados.message || 'Erro ao agendar transferência.', true)
                }

            } catch (error) {
                this.notificar('Não foi possível concluir a solicitação.', true)
                console.error(error)
            } finally {
                this.enviando = false
            }
        },

        async consultarExtrato(pagina = 0) {
            this.consultaExtrato?.abort()
            const consulta = new AbortController()
            this.consultaExtrato = consulta
            this.erroExtrato = ''
            this.carregandoExtrato = true

            try {
                const response = await fetch(`/api/transferencias?page=${pagina}`, { signal: consulta.signal })
                const dados = await response.json()

                if (response.ok) {
                    this.extrato = dados.content
                    this.paginaAtual = dados.number
                    this.totalPaginas = dados.totalPages
                } else {
                    this.erroExtrato = dados.message || 'Erro ao consultar extrato.'
                }
            } catch (error) {
                if (consulta.signal.aborted) return
                this.erroExtrato = 'Não foi possível consultar o extrato.'
                console.error(error)
            } finally {
                if (!consulta.signal.aborted) this.carregandoExtrato = false
            }
        },

        formatarMoeda(valor) {
            return new Intl.NumberFormat('pt-BR', {
                style: 'currency',
                currency: 'BRL'
            }).format(valor)
        },

        formatarData(data) {
            return data.split('-').reverse().join('/')
        },

        limparFormulario() {
            this.transferencia = criarTransferenciaVazia()
        },
    }
})

app.mount('#app')

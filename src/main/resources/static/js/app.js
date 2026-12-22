const app = Vue.createApp({

    data() {
        return {
            titulo: 'Sistema de Transferências',
            subtitulo: 'Agendamento e consulta de transferências financeiras',
            mensagem: '',
            erro: false,
            enviando: false,
            extrato: [],
            transferencia: {
                contaOrigem: '',
                contaDestino: '',
                valor: null,
                dataTransferencia: ''
            }

        }
    },
    mounted() {
        this.consultarExtrato()
    },
    methods: {
        async agendarTransferencia() {
            try {
                if (this.enviando) {
                    return
                }

                this.enviando = true
                this.mensagem = ''
                const response = await fetch('/api/agendar', {
                    method: 'POST',
                    headers: {
                        'Content-Type': 'application/json'
                    },
                    body: JSON.stringify(this.transferencia)
                })

                const dados = await response.json()

                if (response.ok) {
                    this.erro = false
                    this.mensagem = 'Transferência agendada com sucesso!'

                    await this.consultarExtrato()

                } else {
                    this.erro = true
                    this.mensagem = dados.message ||
                        'Erro ao agendar transferência.'
                }

            } catch (error) {
                this.erro = true
                this.mensagem = 'Não foi possível concluir a solicitação.'
                console.error(error)
            } finally {
                this.enviando = false
            }
        },

        async consultarExtrato() {
            try {
                const response = await fetch('/api/extrato')
                const dados = await response.json()

                if (response.ok) {
                    this.extrato = dados
                } else {
                    this.erro = true
                    this.mensagem = dados.message || 'Erro ao consultar extrato.'
                }
            } catch (error) {
                this.erro = true
                this.mensagem = 'Não foi possível consultar o extrato.'
                console.error(error)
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
        }
    }
})

app.mount('#app')
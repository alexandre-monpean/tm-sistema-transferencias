const app = Vue.createApp({

    data() {
        return {
            titulo: 'Sistema de Transferências',
            subtitulo: 'Agendamento e consulta de transferências financeiras',
            mensagem: '',
            erro: false,
            enviando: false,
            transferencia: {
                contaOrigem: '',
                contaDestino: '',
                valor: null,
                dataTransferencia: ''
            }
        }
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
        }
    }
})

app.mount('#app')
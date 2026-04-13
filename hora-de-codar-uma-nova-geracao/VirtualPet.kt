
    class VirtualPet(val nome: String) {
        var nivelDeFome = 50
        var nivelFelicidade = 50
        var nivelCansaco = 2
        var nivelIdade = 0
        var nivelSujeira = 0

        fun alimentar() {
            nivelDeFome -= 15
            println("$nome foi alimentado. O nível de fome diminuiu.")
        }

        fun brincar() {
            nivelFelicidade += 10
            println("$nome está brincando e se sentindo mais feliz.")
            nivelCansaco += 4
            println("$nome Está mais cansado após a brincadeira.")
            nivelSujeira += 10
            println("$nome se sujou após a brincadeira!")
        }

        fun verificarStatus() {
            println("Status atual de $nome:")
            println("Nível de fome: $nivelDeFome")
            println("Nível de felicidade: $nivelFelicidade")
            println("Nível do cansaço: $nivelCansaco")
            println("Idade: $nivelIdade")
            println("Nível de sujeira: $nivelSujeira")
        }

        fun passarTempo() {
            nivelDeFome += 3
            nivelFelicidade -= 3
            nivelCansaco += 10
            nivelIdade++
            println("$nome com o passar do tempo...")
        }

        fun descansar() {
            nivelCansaco -= 35
            println("$nome Descansou!")
            if (nivelCansaco < 0) {
                nivelCansaco = 0
            }
        }

        fun idade() {
            println("Esta é a idade de $nome: ${nivelIdade}")
        }

        fun derrota(): Boolean {
            if (nivelDeFome >= 100) {
            println("$nome morreu de fome!")
            return true
            }

            if (nivelCansaco >= 100) {
            println("$nome ficou muito cansado!")
            return true
            }

            if (nivelFelicidade <= 0) {
            println("$nome ficou triste demais...")
            return true
            }
            return false
        }

        fun tomarbanho() {
            nivelSujeira -= 5
            println("Agora $nome está mais limpinho")
        }
    }
    fun main() {
        println("Bem-vindo ao Simulador de Animal de Estimação Virtual!")
        println("Digite o nome do seu animal de estimação:")
        val nomePet = readLine() ?: "Baltazar Guilherme Tenório"
        val pet = VirtualPet(nomePet)

        while (true) {
            println("\nEscolha uma ação:")
            println("1. Alimentar $nomePet")
            println("2. Brincar com $nomePet")
            println("3. $nomePet, ir descansar")
            println("4. Verificar Idade de $nomePet")
            println("5. Dar banho em $nomePet")
            println("6. Verificar o status de $nomePet")
            println("7. Sair")

            val escolha = readLine()?.toIntOrNull() ?: continue

            when (escolha) {
                1 -> pet.alimentar()
                2 -> pet.brincar()
                3 -> pet.descansar()
                4 -> pet.idade()
                5 -> pet.tomarbanho()
                6 -> pet.verificarStatus()
                7 -> {
                    println("Saindo do Simulador de Animal de Estimação Virtual. Adeus!")
                    return
                }

                else -> println("Escolha inválida. Tente novamente.")
            }

            pet.passarTempo() // Simula o tempo que passa após cada ação
            if (pet.derrota()) {
            break
            }
        }
    }



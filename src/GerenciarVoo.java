import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.*;

public class GerenciarVoo {
    Scanner sc = new Scanner(System.in);
    private Voos[] voos;
    private int quantidade;
    private Status Status;

    public GerenciarVoo() {
        voos = new Voos[5];
        quantidade = 0;
    }
/// /////////////////////////////////////////////////////////////////////////
    public void iniciar() {

        int opcao;
        do {
            System.out.println("\n========== PAINEL DE VOOS ==========");
            System.out.println("1 - Cadastrar voo");
            System.out.println("2 - Listar voos");
            System.out.println("3 - Alterar informações de voo");
            System.out.println("4 - Consulta voo específico");
            System.out.println("5 - Alterar status");
            System.out.println("6 - Excluir voo");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção válida: ");
            opcao = sc.nextInt();
            sc.nextLine();
            switch (opcao) { // seleção do menu acima para cadastro dos voos

                case 1:
                    cadastrarVoo();
                    break;

                case 2:
                    listarVoos();
                    break;

                case 3:
                    alterarInformacao();
                    break;
                case 4:
                    consultaVoo();
                    break;
                case 5:
                    alterarStatus();
                    break;

                case 6:
                    excluirVoo();
                    break;

                case 0:
                    System.out.println("Encerrando sistema.");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }
        while (opcao != 0);
    }
/// ////////////////////////////////////////////////////////////////////////////////////////////////
    public void cadastrarVoo() {

        if (quantidade == voos.length) { // quantidade igual o tamanho do vetor
            System.out.println("Limite de voos atingido!");
            return;
        }

        System.out.print("Número do voo: ");
        String numeroVoo = sc.nextLine().toUpperCase();
        while (numeroVoo.trim().isEmpty()) {
            System.out.println("O número do voo não pode ficar vazio!");
            System.out.print("Número do voo: ");
            numeroVoo = sc.nextLine();

        }

        if (buscarVoo(numeroVoo) != -1) {
            System.out.println("Já existe um voo cadastrado com esse número!");
            return;
        }

        System.out.print("Companhia aérea: ");
        String companhia = sc.nextLine().toUpperCase();
        while (companhia.trim().isEmpty()) {
            System.out.println("A companhia aérea não pode ficar em branco. Digite o nome da companhia aérea!");
            System.out.print("Companhia aérea: ");
            companhia = sc.nextLine().toUpperCase();
        }
        //System.out.print("Horário de embarque: ");
        //LocalTime horarioEmbarque = LocalTime.parse(sc.nextLine());
        LocalTime horarioEmbarque = null;

        while (horarioEmbarque == null) {
            System.out.print("Digite o horário de embarque. Utilize HH:mm: ");
            String horarioEntrada = sc.nextLine().trim(); // Digitar o horário. O Trim serve para remover os espaços em branco no início e no final.

            if (horarioEntrada.isEmpty()) {
                System.out.println("O horário não pode ficar em branco!");
                continue;
            }

            try {
                horarioEmbarque = LocalTime.parse(horarioEntrada);
            } catch (DateTimeParseException e) {
                System.out.println("Horário inválido! Utilize HH:mm.");
            }
        }
///
        LocalTime horarioSaida = null;

        while (horarioSaida == null) {
            System.out.print("Digite o horário de saida. Utilize HH:mm: ");
            String horarioPartida = sc.nextLine().trim(); // Digitar o horário. O Trim serve para remover os espaços em branco no início e no final.

            if (horarioPartida.isEmpty()) {
                System.out.println("O horário não pode ficar em branco!");
                continue;
            }
            try {
                horarioSaida = LocalTime.parse(horarioPartida);

                if (horarioSaida.isBefore(horarioEmbarque) ||
                        horarioSaida.equals(horarioEmbarque)) {

                    System.out.println("O horário de saída não pode ser anterior ou igual ao horário de embarque!");

                    horarioSaida = null;
                }

            } catch (DateTimeParseException e) {
                System.out.println("Horário inválido! Utilize HH:mm.");
            }
        }
                // }

                System.out.print("Destino: ");
                String destino = sc.nextLine();
                while (destino.trim().isEmpty()) {
                    System.out.println("O campo destino deve ser preenchido!");
                    System.out.print("Destino: ");
                    destino = sc.nextLine().toUpperCase();
                }
                this.Status = Status.PREVISTO;

                Voos voo = new Voos(numeroVoo, companhia, destino, horarioEmbarque, horarioSaida);

                voos[quantidade] = voo;
                quantidade++; // adicionar a quantidade ao vetor

                System.out.println("Voo cadastrado com sucesso!");
            }

/// /////////////////////////////////////////////////////////////////
        public void listarVoos () {

            if (quantidade == 0) { // Se não tiver voo ele ele não terá nada para listar
                System.out.println("Nenhum voo cadastrado.");
                return;
            }

            System.out.println("+-----------------+-----------------+-----------------+----------------------+----------------------+--------------------+");

    System.out.printf("| %-15s | %-15s | %-15s | %-20s | %-20s | %-18s |%n", "Número do Voo", "Companhia", "Destino", "Horário embarque", "Horário saída", "Status"
    );

    System.out.println("+-----------------+-----------------+-----------------+----------------------+----------------------+--------------------+");

    for (int i = 0; i < quantidade; i++) {
        voos[i].exibirVoo();
    }

    System.out.println("+-----------------+-----------------+-----------------+----------------------+----------------------+--------------------+");
}
/// /////////////////////////////////////////////////////////////
        public void alterarInformacao () {
            System.out.print("Número do voo: ");
            String numeroVoo = sc.nextLine().toUpperCase();
            int posicao = buscarVoo(numeroVoo);
            
            if (posicao == -1) {
                System.out.println("Voo não encontrado. ");
                return;

            }
            
            if (voos[posicao].getStatus() == Status.DECOLOU) {
                System.out.println("Não é permitido alterar dados de um voo que já decolou!");
                return;

            }

            System.out.print("Nova companhia aérea: ");
            String novaCompanhia = sc.nextLine().toUpperCase();

            while (novaCompanhia.trim().isEmpty()) {
                System.out.println("A companhia aérea não pode ficar vazia!");
                System.out.println("Novo companhia aérea: ");
                novaCompanhia = sc.nextLine().toUpperCase();

            }

            LocalTime novoHorarioEmbarque = null;
            
            while (novoHorarioEmbarque == null) {
                System.out.print("Novo horário de embarque. Utilize HH:mm): ");
                String entrada = sc.nextLine().trim();

                try {
                    novoHorarioEmbarque = LocalTime.parse(entrada);
                } catch (DateTimeParseException e) {
                    System.out.println("Horário inválido! Utilize HH:mm. ");

                }
            }

            LocalTime novoHorarioSaida = null;
            
            while (novoHorarioSaida == null) {
                System.out.print("Novo horário de saída. Utilize HH:mm): ");
                String entrada = sc.nextLine().trim();

                try {
                    novoHorarioSaida = LocalTime.parse(entrada);

                     if (!novoHorarioSaida.isAfter(novoHorarioEmbarque)) {
                        System.out.println("A saída deve ser depois do embarque! ");
                        novoHorarioSaida = null;
                     }

                }  catch (DateTimeParseException e) {
                    System.out.println("Horário inválido! Utilize HH:mm. ");

                }
            }

            System.out.print("Novo destino: ");
            String novoDestino = sc.nextLine().toUpperCase();

                    while (novoDestino.trim().isEmpty()) {
                        System.out.println("O destino não pode ficar vazio");
                        System.out.print("Novo destino: ");
                        novoDestino = sc.nextLine().toUpperCase();

                    }
            voos[posicao].setCompanhia(novaCompanhia);
            voos[posicao].setHorarioEmbarque(novoHorarioEmbarque);
            voos[posicao].setHorarioSaida(novoHorarioSaida);
            voos[posicao].setDestino(novoDestino);

            System.out.println("Informações do voo atualizadas com sucesso! ");
            
        } 


/// ///////////////////////////////////////////////

public void consultaVoo(){
    System.out.print("Número do voo: ");
    String numeroVoo = sc.nextLine();
    int posicao = buscarVoo(numeroVoo);
    if (posicao == -1) {
        System.out.println("Voo não encontrado.");
        return;
}
System.out.println("+-----------------+-----------------+-----------------+----------------------+----------------------+--------------------+");

System.out.printf("| %-15s | %-15s | %-15s | %-20s | %-20s | %-18s |%n", "Número do Voo", "Companhia", "Destino", "Horário embarque", "Horário saída", "Status"
);

System.out.println("+-----------------+-----------------+-----------------+----------------------+----------------------+--------------------+");

voos[posicao].exibirVoo();

System.out.println("+-----------------+-----------------+-----------------+----------------------+----------------------+--------------------+");
}

///////////////
    
        public void alterarStatus () {

            System.out.print("Número do voo: ");
            String numeroVoo = sc.nextLine();
            int posicao = buscarVoo(numeroVoo);
            if (posicao == -1) {
                System.out.println("Voo não encontrado.");
                return;
            }
            Status statusAtual = voos[posicao].getStatus(); // voos[posicao].getStatus(); percorre o vetor voos e pega o status autal dele e guarda na variável statusAtual.
            Status proximo = proximoStatus(statusAtual); // proximoStatus(statusAtual); cai no metodo com if/else e usa o valor guardado na variável statusAtual para iniciar a comparação

            if (proximo == null) {
                System.out.println("Este voo já decolou. Não há status a ser adicionado");
                return;
            }
            System.out.print("Confirma a mudança de Status (S/N)?: ");
            String resposta = sc.nextLine();

            if (resposta.equalsIgnoreCase("S")) { // confirmar se deseja realmente alterar o status
                voos[posicao].setStatus(proximo); // vai no vetor voos e define qual seria o próximo status de acordo com o metodo proximoStatus
                System.out.println("Status de voo atualizado!");
            } else {
                System.out.println("Operação cancelada.");
            }
        }
////////////////////////////////////
        private Status proximoStatus (Status atual){
            if (atual == Status.PREVISTO) {
                return Status.CONFIRMADO;
            } else if (atual == Status.CONFIRMADO) {
                return Status.EMBARQUE_EM_CURSO;
            } else if (atual == Status.EMBARQUE_EM_CURSO) {
                return Status.EMBARQUE_ENCERRADO;
            } else if (atual == Status.EMBARQUE_ENCERRADO) {
                return Status.DECOLOU;
            }
            return null;

        }
/////////////////////////////////////////
        public void excluirVoo () {

            System.out.print("Número do voo: ");
            String codigo = sc.nextLine();

            int posicao = buscarVoo(codigo); // busca o codigo do voo para excluir

            if (posicao == -1) {
                System.out.println("Voo não encontrado.");
                return;
            }
            if (voos[posicao].getStatus() == Status.DECOLOU) { // Vai percorrer o vetor e procurar qual o número do voo, vai pegar o status pelo getStatus e vai comparar para ver se o status é decolou
                System.out.print("Confirma a exclusão de Status (S/N)?: ");
                String resposta = sc.nextLine();
//while(resposta) !!!!!!!!!! Tem que ver se você vai querer que ele fique repetindo para digitar algo com S OU N ou se, caso digite algo diferente disso, ele volta para o menu
                if (resposta.equalsIgnoreCase("S")) {
                    for (int i = posicao; i < quantidade - 1; i++) { // Se o status for decolar ele vai realizar a exclusão do voo
                        voos[i] = voos[i + 1];
                    }

                    voos[quantidade - 1] = null;
                    quantidade--;

                    System.out.println("Voo excluído!");
                }
            } else {
                System.out.println("Operação não autorizada!");
            }
        }
/// //////////////////////////////////////////////////////////////////////////
        private int buscarVoo (String codigo){

            for (int i = 0; i < quantidade; i++) {

                if (voos[i].getNumeroVoo().equals(codigo)) {
                    return i;
                }
            }
            return -1;
        }
    }

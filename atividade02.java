/* EXERCICIO 01 */
    /* Obejeto:*/
    public class ProjetoLivraria{
        public static void main(String[] args){
            
            Livro obj1 = new Livro();
            obj1.nome = "O Despertar da Lua Caida";
            obj1.paginas = 500;
            obj1.lancamento = 2023;
            obj1.preco = 89.90;
            
            Livro obj2 = new Livro();
            obj2.nome = "The Witcher: O Ultimo Desejo";
            obj2.paginas = 300;
            obj2.lancamento = 1994;
            obj2.preco = 74.90;
            
            System.out.println("Livro 1:");
            System.out.println("Título: " + obj1.nome);
            System.out.println("Páginas: " + obj1.paginas);
            System.out.println("Ano: " + obj1.lancamento);
            System.out.println("Preço: R$ " + obj1.preco);

            System.out.println("\nLivro 2:");
            System.out.println("Título: " + obj2.nome);
            System.out.println("Páginas: " + obj2.paginas);
            System.out.println("Ano: " + obj2.lancamento);
            System.out.println("Preço: R$ " + obj2.preco);

            
            obj1.vender();
            obj2.cadastro();
        }
    }

    /*Classe Livros: */
    class Livro{

        String nome;
        int paginas;
        int lancamento;
        double preco;
        
        void cadastro(){
            System.out.println("Livro cadastrado no Banco de Dados");
        }
        
        double calcFrete(String cep ){
            double valor = 10;
            System.out.println("Calculo de frente para o CEP" + cep);
            return valor;
        }
        
        void vender(){
            System.out.printf("Vendendo livro pro %.2f\n", preco);
        }
        
        String trocar(){
            return"Livro trocado!";
        }
    }


/* EXERCICIO 02 */
    /*Classe CLiente: */
    class Livro{

        String nome;
        int paginas;
        int lancamento;
        double preco;
        
        void cadastro(){
            System.out.println("Livro cadastrado no Banco de Dados");
        }
        
        double calcFrete(String cep ){
            double valor = 10;
            System.out.println("Calculo de frente para o CEP" + cep);
            return valor;
        }
        
        void vender(){
            System.out.printf("Vendendo livro pro %.2f", preco);
        }
        
        String trocar(){
            return"Livro trocado!";
        }
    }



/* EXERCICIO 03 */
    /*Objeto: */
    public class Projetoaluno{
        public static void main(String[] args){
            
            Aluno p1 = new Aluno();
            p1.nome = "Giovanna Veira";
            p1.matricula = 12003400;
            p1.notaAV1 = 9;
            p1.notaAV2 = 8;
            
            Aluno p2 = new Aluno();
            p2.nome = "Marcelle Lopes";
            p2.matricula = 56007800;
            p2.notaAV1 = 5;
            p2.notaAV2 = 8;
            
            p1.Dados();
            p1.Media();
            
            System.out.println();
            
            p2.Dados();
            p2.Media();
        }
    }

    /* Classe */
    class Aluno{
        
        String nome;
        int matricula;
        double notaAV1;
        double notaAV2;
        
        void Dados(){
            System.out.println("Nome: " + nome + "\nMatrícula: " + matricula + "\nNota AV1: " + notaAV1 + "\nNota AV2: " + notaAV2);
            
            
        }    
        void Media(){
            double media = (notaAV1 + notaAV2) / 2;
            
            if (media >= 7){
                System.out.println("Sua media é" + media + " APROVADO!");
            }else{
                System.out.println("Sua media é" + media + " REPROVADO!");
            }

        }
    }

/* EXERCICIO 04*/

    public class Main{
        public static void main(String[] args){
            
            ContaBancaria conta1 = new ContaBancaria("140707","Miguel",700);
            ContaBancaria conta2 = new ContaBancaria("180307","Giovanna",2000);
            
            conta1.consulta();
            conta1.depositar(300);
            conta1.sacar(120);
            conta1.consulta();
            
            System.out.println("--------------------------------------------");
            
            conta2.consulta();
            conta2.depositar(150);
            conta2.sacar(4000);
            conta2.consulta();
                
        }
    }
    /* Classe */
    class ContaBancaria{
    
        private String id;
        private String titular;
        private double saldo;
        
        public ContaBancaria(String id,String titular,double saldoInicial){
            this.id = id;
            this.titular = titular;
            this.saldo = saldoInicial;
        }
        
        public void depositar(double valor){
            if (valor > 0){
                saldo += valor;
                System.out.println("Deposito de R$ " + valor + " realizado com sucesso!");
            }else{
                System.out.println("Valor do deposito invalido!");
            }
        }
        public void sacar(double valor){
            if (valor <= saldo){
                System.out.println("Saque de R$ " + valor + " realizado com sucesso!");
            }else{
                System.out.println("Saldo insuficiente para saque!");
            }
        }
        
        public void consulta(){
            System.out.println("Saldo atual da conta " + id + " é de R$ " + saldo);
        }
        
    }

/* EXERCICIO 05*/
    public class ProjetoCarro {
        public static void main(String[] args) {

            Carro car1 = new Carro();

            car1.marca = "Chevrolet";
            car1.modelo = "Camaro SS";
            car1.ano = 2012;

            car1.detalhes();
            car1.abastecer(5);
            car1.ligarCarro();
            
            System.out.println();
            System.out.println("--------------------------------------------------");
            System.out.println();
            
            Carro car2 = new Carro();
            
            car2.marca = "Nissan";
            car2.modelo = "Skyline";
            car2.ano = 2002;
            
            car2.detalhes();
            car2.abastecer(0);
            car2.ligarCarro();
        }
    }
    /* Classe carro*/
    class Carro {
 
        String marca;
        String modelo;
        int ano;
        private double gas;

        void detalhes() {
            System.out.println("O carro é um " + marca + ", modelo " + modelo + " de " + ano);
        }

        public void abastecer(double quantidade) {
            if (quantidade > 0) {
                gas += quantidade;
                System.out.println("Seu tanque foi abastecido com sucesso!\nFoi adicionado: " + gas + " L");
            } else {
                System.out.println("Não abastecido!");
            }
        }

        void ligarCarro() {
            System.out.println("Sistemas ligados e funcionando com sucesso!");
        }
    }

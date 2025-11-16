/**
 * MaquinaIngressos modela uma máquina de ingressos ingênua que
 * emite ingressos de preço fixo.
 * O preço de um ingresso é definido através do construtor.
 * É uma máquina ingênua porque ela confia que os clientes
 * colocarão a quantidade de dinheiro suficiente antes de tentar
 * emitir um ingresso.
 * Ela também assume que os clientes colocarão quantidades
 * razoáveis.
 * 
 * Traduzido por Julio César Alves - 2023-08-31
 *
 * @author David J. Barnes and Michael Kölling
 * @version 2016.02.29
 */
public class MaquinaIngressos
{
    // O preço de um ingresso desta máquina
    private int preco;
    // A quantidade de dinheiro que o usuário colocou até o momento.
    private int saldo;
    // A quantidade total de dinheiro coletada pela máquina.
    private int total;
    
    //Nome da Empresa
    private String nomeEmpresa;

    /**
     * Cria uma máquina que emite ingressos de um dado preço.
     * Note que o preço deve ser maior que zero, e não tem
     * nenhuma verificação para garantir isso.
     */
    public MaquinaIngressos(int custoIngresso, String nome)
    {
        preco = custoIngresso;
        saldo = 0;
        total = 0;
        nomeEmpresa = nome;
    }
    
    /**
     * Cria uma máquina que emite ingressos de um dado preço.
     * Note que o preço deve ser maior que zero, e não tem
     * nenhuma verificação para garantir isso.
     */
    public MaquinaIngressos(String nome)
    {
        preco = 500;
        saldo = 0;
        total = 0;
        nomeEmpresa = nome;
    }

    /**
     * Retorna o preço do ingresso.
     */
    public int obterPreco()
    {
        return preco;
    }

    /**
     * Retorna a quantidade de dinheiro já inserida para o
     * próximo ingresso.
     */
    public int obterSaldo()
    {
        return saldo;
    }

    /**
     * Recebe uma quantidade de dinheiro de um cliente.
     */
    public void inserirDinheiro(int quantidade)
    {
        saldo = saldo + quantidade;
    }

    /**
     * Imprime um ingresso.
     * Atualiza o total coletado e reduz o saldo para zero.
     */
    public void imprimirIngresso(String nomeComprador)
    {
        // Simula a impressão de um ingresso
        System.out.println("##################");
        System.out.println("#  " + nomeEmpresa);
        System.out.println("# Ingresso");
        double formatar = preco/100.0;
        System.out.printf("# R$: %.2f .", (double)formatar);
        System.out.println();
        System.out.println("Comprador: " + nomeComprador);
        System.out.println("##################");
        System.out.println();

        // Atualiza o total coletado com o saldo
        total = total + saldo;
        // Zera o saldo
        saldo = 0;
    }
    /* Resposta 1.3:
     * Eh um metodo de acesso, pois acessa a variavel "total" e tras de volta o
     * valor agregado a ela.
    */
    public int getTotal()
    {
        return total;
    }
    
    
    /* Resposta 1.4:
     * Eh um metodo de modificador, pois modifica o valor da variavel total para
     * que quando chamado total = 0.
    */
    public void setEsvaziar()
    {
        total = 0;
    }
    
    public String getNome()
    {
        return nomeEmpresa;
    }
}

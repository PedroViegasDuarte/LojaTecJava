import controller.LojaController;

public class Main {
    public static void main(String[] args) {
        LojaController controller = new LojaController();

        controller.cadastrarProduto("Notebook", 8000.00);
        controller.cadastrarProduto("Mouse", 600.00);
        controller.cadastrarProduto("Teclado", 450.00);
        controller.cadastrarProduto("Headset", 750.00);
        controller.cadastrarProduto("Microfone", 250.00);

        System.out.println("===== Lista de Produtos =====");
        controller.listarProdutos();
    }
}

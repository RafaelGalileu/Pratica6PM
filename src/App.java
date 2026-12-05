import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        Scanner entrada = new Scanner(System.in);

        Repositorio<Produto> produtos = new Repositorio<>();
        Repositorio<Fornecedor> fornecedores = new Repositorio<>();

        int escolha = 0;

        while (escolha != 9) {

            System.out.println("1 - Cadastrar produto");
            System.out.println("2 - Listar produtos");
            System.out.println("3 - Buscar produtos por critério");
            System.out.println("4 - Ordenar produtos");
            System.out.println("5 - Aplicar ação sobre os produtos");
            System.out.println("6 - Gerar produtos automaticamente");
            System.out.println("7 - Cadastrar fornecedor");
            System.out.println("8 - Listar fornecedores");
            System.out.println("9 - Encerrar");

            escolha = entrada.nextInt();
            entrada.nextLine();

            if (escolha == 1) {

                System.out.println("Digite o código do produto (0 para voltar)");
                int codigo = entrada.nextInt();
                entrada.nextLine();

                if (codigo != 0) {

                    if (!produtos.buscar(p -> p.getCodigo() == codigo).isEmpty()) {

                        System.out.println("Já existe um produto com esse código");
                    }

                    else {

                        System.out.println("Digite o nome");
                        String nome = entrada.nextLine();

                        System.out.println("Digite a categoria");
                        String categoria = entrada.nextLine();

                        System.out.println("Digite a quantidade");
                        int quantidade = entrada.nextInt();
                        entrada.nextLine();

                        System.out.println("Digite o preço");
                        double preco = 0;

                        try {

                            preco = Double.parseDouble(entrada.nextLine().replace(",", "."));

                        } catch (NumberFormatException e) {

                            preco = 0;
                        }

                        try {

                            produtos.adicionar(new Produto(codigo, nome, categoria, quantidade, preco));

                            System.out.println("Produto cadastrado");

                        } catch (ValorInvalidoException e) {

                            System.out.println(e.getMessage());
                        }
                    }
                }
            }

            else if (escolha == 2) {

                if (produtos.tamanho() == 0) {

                    System.out.println("Nenhum produto cadastrado");
                }

                int posicao = 1;

                for (Produto produto : produtos.listar()) {

                    System.out.println(posicao + " - " + produto);
                    posicao++;
                }
            }

            else if (escolha == 3) {

                System.out.println("1 - Quantidade inferior a 5 unidades");
                System.out.println("2 - Preço superior a R$ 1000");
                System.out.println("3 - Categoria específica");
                System.out.println("0 - Voltar");

                int criterio = entrada.nextInt();
                entrada.nextLine();

                List<Produto> encontrados = null;

                if (criterio == 1) {

                    encontrados = produtos.buscar(p -> p.getQuantidade() < 5);
                }

                else if (criterio == 2) {

                    encontrados = produtos.buscar(p -> p.getPreco() > 1000);
                }

                else if (criterio == 3) {

                    System.out.println("Digite a categoria");
                    String categoria = entrada.nextLine();

                    encontrados = produtos.buscar(p -> p.pertenceCategoria(categoria));
                }

                else if (criterio != 0) {

                    System.out.println("Opção inválida");
                }

                if (encontrados != null) {

                    if (encontrados.isEmpty()) {

                        System.out.println("Nenhum produto encontrado");
                    }

                    for (Produto produto : encontrados) {

                        System.out.println(produto);
                    }
                }
            }

            else if (escolha == 4) {

                System.out.println("1 - Ordenar por nome");
                System.out.println("2 - Ordenar por preço");
                System.out.println("3 - Ordenar por quantidade");
                System.out.println("0 - Voltar");

                int criterio = entrada.nextInt();
                entrada.nextLine();

                if (criterio == 1) {

                    produtos.ordenar(Comparator.comparing(Produto::getNome, String.CASE_INSENSITIVE_ORDER));
                }

                else if (criterio == 2) {

                    produtos.ordenar(Comparator.comparingDouble(Produto::getPreco));
                }

                else if (criterio == 3) {

                    produtos.ordenar(Comparator.comparingInt(Produto::getQuantidade));
                }

                else if (criterio != 0) {

                    System.out.println("Opção inválida");
                }

                if (criterio >= 1 && criterio <= 3) {

                    System.out.println("Produtos ordenados");

                    produtos.paraCada(produto -> System.out.println(produto));
                }
            }

            else if (escolha == 5) {

                System.out.println("1 - Exibir todos os produtos");
                System.out.println("2 - Aplicar desconto em todos os preços");
                System.out.println("3 - Adicionar unidades ao estoque de todos os produtos");
                System.out.println("4 - Consultar nome e preço de um produto");
                System.out.println("0 - Voltar");

                int acao = entrada.nextInt();
                entrada.nextLine();

                if (acao == 1) {

                    if (produtos.tamanho() == 0) {

                        System.out.println("Nenhum produto cadastrado");
                    }

                    produtos.paraCada(produto -> System.out.println(produto));
                }

                else if (acao == 2) {

                    System.out.println("Digite o percentual de desconto (0 para voltar)");
                    double percentual = Double.parseDouble(entrada.nextLine().replace(",", "."));

                    if (percentual < 0 || percentual >= 100) {

                        System.out.println("Percentual inválido");
                    }

                    else if (percentual > 0) {

                        produtos.paraCada(produto -> produto.setPreco(produto.getPreco() * (1 - percentual / 100)));

                        System.out.println("Desconto aplicado");
                    }
                }

                else if (acao == 3) {

                    System.out.println("Digite quantas unidades adicionar (0 para voltar)");
                    int unidades = entrada.nextInt();
                    entrada.nextLine();

                    if (unidades < 0) {

                        System.out.println("Quantidade inválida");
                    }

                    else if (unidades > 0) {

                        produtos.paraCada(produto -> produto.setQuantidade(produto.getQuantidade() + unidades));

                        System.out.println("Estoque atualizado");
                    }
                }

                else if (acao == 4) {

                    if (produtos.tamanho() == 0) {

                        System.out.println("Nenhum produto cadastrado");
                    }

                    else {

                        int posicao = 1;

                        for (Produto produto : produtos.listar()) {

                            System.out.println(posicao + " - " + produto.getNome());
                            posicao++;
                        }

                        System.out.println("Digite a posição do produto (0 para voltar)");
                        int escolhido = entrada.nextInt();
                        entrada.nextLine();

                        if (escolhido != 0) {

                            if (escolhido < 1 || escolhido > produtos.tamanho()) {

                                System.out.println("Posição inválida");
                            }

                            else {

                                Produto produto = produtos.obter(escolhido - 1);

                                String nome = produtos.transformar(produto, Produto::getNome);
                                double preco = produtos.transformar(produto, Produto::getPreco);

                                System.out.println(nome + " - R$ " + String.format("%.2f", preco));
                            }
                        }
                    }
                }

                else if (acao != 0) {

                    System.out.println("Opção inválida");
                }
            }

            else if (escolha == 6) {

                System.out.println("Quantos produtos deseja gerar? (0 para voltar)");
                int quantidade = entrada.nextInt();
                entrada.nextLine();

                if (quantidade < 0) {

                    System.out.println("Quantidade inválida");
                }

                else if (quantidade > 0) {

                    int codigoInicial = produtos.listar().stream().mapToInt(Produto::getCodigo).max().orElse(0) + 1;

                    produtos.gerar(new GeradorProdutos(codigoInicial), quantidade);

                    System.out.println(quantidade + " produtos gerados");
                }
            }

            else if (escolha == 7) {

                System.out.println("Digite o código do fornecedor (0 para voltar)");
                int codigo = entrada.nextInt();
                entrada.nextLine();

                if (codigo != 0) {

                    if (!fornecedores.buscar(f -> f.getCodigo() == codigo).isEmpty()) {

                        System.out.println("Já existe um fornecedor com esse código");
                    }

                    else {

                        System.out.println("Digite o nome");
                        String nome = entrada.nextLine();

                        System.out.println("Digite o CNPJ");
                        String cnpj = entrada.nextLine();

                        try {

                            fornecedores.adicionar(new Fornecedor(codigo, nome, cnpj));

                            System.out.println("Fornecedor cadastrado");

                        } catch (ValorInvalidoException e) {

                            System.out.println(e.getMessage());
                        }
                    }
                }
            }

            else if (escolha == 8) {

                if (fornecedores.tamanho() == 0) {

                    System.out.println("Nenhum fornecedor cadastrado");
                }

                fornecedores.paraCada(fornecedor -> System.out.println(fornecedor));
            }

            else if (escolha == 9) {

                System.out.println("Encerrando programa");
            }

            else {

                System.out.println("Escolha inválida");
            }
        }

        entrada.close();
    }

}

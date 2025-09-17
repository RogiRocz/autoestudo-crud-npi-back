package com.example.app.config;

import com.example.app.model.Product;
import com.example.app.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class DatabaseSeeder implements CommandLineRunner {

    @Autowired
    private ProductRepo productRepo;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Verificando e populando o banco de dados se necessário...");

        if (productRepo.count() == 0) {
            System.out.println("Banco de dados vazio. Populando com dados de exemplo...");

            Product p1 = new Product("Arroz 5kg", 25.99, "Alimentos");
            Product p2 = new Product("Feijão Carioca 1kg", 7.50, "Alimentos");
            Product p3 = new Product("Macarrão Espaguete 500g", 4.20, "Alimentos");
            Product p4 = new Product("Óleo de Soja 900ml", 8.90, "Alimentos");
            Product p5 = new Product("Açúcar Refinado 1kg", 3.80, "Alimentos");
            Product p6 = new Product("Sal Refinado 1kg", 2.10, "Alimentos");
            Product p7 = new Product("Café em Pó 500g", 15.00, "Alimentos");
            Product p8 = new Product("Leite Integral 1L", 5.20, "Laticínios");
            Product p9 = new Product("Queijo Mussarela 500g", 28.00, "Laticínios");
            Product p10 = new Product("Iogurte Natural 170g", 3.50, "Laticínios");
            Product p11 = new Product("Pão Francês (unidade)", 0.50, "Padaria");
            Product p12 = new Product("Bolacha Água e Sal 200g", 3.10, "Biscoitos");
            Product p13 = new Product("Refrigerante Cola 2L", 7.00, "Bebidas");
            Product p14 = new Product("Suco de Laranja 1L", 6.50, "Bebidas");
            Product p15 = new Product("Água Mineral sem Gás 1.5L", 2.80, "Bebidas");
            Product p16 = new Product("Cerveja Lager Lata 350ml", 3.20, "Bebidas Alcoólicas");
            Product p17 = new Product("Sabonete em Barra", 2.00, "Higiene Pessoal");
            Product p18 = new Product("Shampoo 300ml", 12.00, "Higiene Pessoal");
            Product p19 = new Product("Condicionador 300ml", 13.00, "Higiene Pessoal");
            Product p20 = new Product("Pasta de Dente 90g", 4.50, "Higiene Pessoal");
            Product p21 = new Product("Papel Higiênico 12 rolos", 18.00, "Limpeza");
            Product p22 = new Product("Detergente Líquido 500ml", 3.50, "Limpeza");
            Product p23 = new Product("Amaciante de Roupa 500ml", 9.00, "Limpeza");
            Product p24 = new Product("Sabão em Pó 1kg", 10.00, "Limpeza");
            Product p25 = new Product("Desinfetante 500ml", 6.00, "Limpeza");
            Product p26 = new Product("Esponja de Cozinha (pack com 3)", 4.00, "Limpeza");
            Product p27 = new Product("Fósforos (caixa)", 1.50, "Outros");
            Product p28 = new Product("Vela (unidade)", 2.00, "Outros");
            Product p29 = new Product("Pilha AA (pack com 4)", 8.00, "Outros");
            Product p30 = new Product("Fita Adesiva Transparente", 5.00, "Outros");
            Product p31 = new Product("Saco de Lixo 30L (pack com 10)", 7.00, "Outros");
            Product p32 = new Product("Presunto Fatiado 200g", 15.00, "Frios");
            Product p33 = new Product("Mussarela Fatiada 200g", 12.00, "Frios");
            Product p34 = new Product("Mortadela Fatiada 200g", 8.00, "Frios");
            Product p35 = new Product("Carne Moída 500g", 20.00, "Açougue");
            Product p36 = new Product("Filé de Frango 1kg", 25.00, "Açougue");
            Product p37 = new Product("Linguiça Calabresa 500g", 18.00, "Açougue");
            Product p38 = new Product("Ovo Branco (dúzia)", 10.00, "Hortifruti");
            Product p39 = new Product("Tomate (kg)", 5.00, "Hortifruti");
            Product p40 = new Product("Cebola (kg)", 4.00, "Hortifruti");
            Product p41 = new Product("Batata (kg)", 6.00, "Hortifruti");
            Product p42 = new Product("Alface (unidade)", 3.00, "Hortifruti");
            Product p43 = new Product("Banana (kg)", 4.50, "Hortifruti");
            Product p44 = new Product("Maçã (kg)", 7.00, "Hortifruti");
            Product p45 = new Product("Laranja (kg)", 3.00, "Hortifruti");
            Product p46 = new Product("Pera (kg)", 8.00, "Hortifruti");
            Product p47 = new Product("Uva (bandeja)", 12.00, "Hortifruti");
            Product p48 = new Product("Picolé (unidade)", 2.50, "Congelados");
            Product p49 = new Product("Pizza Congelada Grande", 22.00, "Congelados");
            Product p50 = new Product("Batata Frita Congelada 400g", 10.00, "Congelados");

            List<Product> allProducts = Arrays.asList(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, 
                                                      p11, p12, p13, p14, p15, p16, p17, p18, p19, p20, 
                                                      p21, p22, p23, p24, p25, p26, p27, p28, p29, p30, 
                                                      p31, p32, p33, p34, p35, p36, p37, p38, p39, p40, 
                                                      p41, p42, p43, p44, p45, p46, p47, p48, p49, p50);

            productRepo.saveAll(allProducts);

            System.out.println("Banco de dados populado com sucesso!");
        } else {
            System.out.println("O banco de dados já contém dados. Nenhum dado novo foi inserido.");
        }
    }
}
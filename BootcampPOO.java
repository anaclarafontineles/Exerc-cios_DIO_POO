import java.awt.*;
import java.time.LocalDate;
import java.util.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

// Classes do domínio (implementando os conceitos de POO)
abstract class Conteudo {
    protected static final double XP_PADRAO = 10d; // Constante
    private String titulo; // Encapsulamento: atributo privado
    private String descricao; // Encapsulamento: atributo privado

    public abstract double calcularXp(); // Método abstrato (Abstração)

    // Getters e Setters (Encapsulamento)
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}

class Curso extends Conteudo { // Herança: Curso herda de Conteudo
    private int cargaHoraria;

    @Override
    public double calcularXp() { // Polimorfismo: implementação específica
        return XP_PADRAO * cargaHoraria;
    }

    public Curso() {
        // Construtor padrão
    }

    // Encapsulamento: getters e setters
    public int getCargaHoraria() {
        return cargaHoraria;
    }

    public void setCargaHoraria(int cargaHoraria) {
        this.cargaHoraria = cargaHoraria;
    }

    @Override
    public String toString() { // Polimorfismo: sobrescrita do método toString
        return "Curso{" +
                "titulo='" + getTitulo() + '\'' +
                ", descricao='" + getDescricao() + '\'' +
                ", cargaHoraria=" + cargaHoraria +
                '}';
    }
}

class Mentoria extends Conteudo { // Herança: Mentoria herda de Conteudo
    private LocalDate data;

    @Override
    public double calcularXp() { // Polimorfismo: implementação específica
        return XP_PADRAO + 20d;
    }

    public Mentoria() {
        // Construtor padrão
    }

    // Encapsulamento: getters e setters
    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    @Override
    public String toString() { // Polimorfismo: sobrescrita do método toString
        return "Mentoria{" +
                "titulo='" + getTitulo() + '\'' +
                ", descricao='" + getDescricao() + '\'' +
                ", data=" + data +
                '}';
    }
}

class Dev {
    private String nome;
    private Set<Conteudo> conteudosInscritos = new LinkedHashSet<>(); // Composição
    private Set<Conteudo> conteudosConcluidos = new LinkedHashSet<>(); // Composição

    public void inscreverBootcamp(Bootcamp bootcamp) {
        this.conteudosInscritos.addAll(bootcamp.getConteudos()); // Associação
        bootcamp.getDevsInscritos().add(this); // Associação bidirecional
    }

    public void progredir() {
        Optional<Conteudo> conteudo = this.conteudosInscritos.stream().findFirst();
        if (conteudo.isPresent()) {
            this.conteudosConcluidos.add(conteudo.get());
            this.conteudosInscritos.remove(conteudo.get());
        } else {
            System.err.println("Você não está matriculado em nenhum conteúdo!");
        }
    }

    public double calcularTotalXp() {
        return this.conteudosConcluidos.stream()
                .mapToDouble(Conteudo::calcularXp) // Polimorfismo: chamada do método calcularXp()
                .sum();
    }

    // Encapsulamento: getters e setters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Set<Conteudo> getConteudosInscritos() {
        return conteudosInscritos;
    }

    public Set<Conteudo> getConteudosConcluidos() {
        return conteudosConcluidos;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Dev dev = (Dev) o;
        return Objects.equals(nome, dev.nome);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome);
    }

    @Override
    public String toString() {
        return nome;
    }
}

class Bootcamp {
    private String nome;
    private String descricao;
    private final LocalDate dataInicial = LocalDate.now();
    private final LocalDate dataFinal = dataInicial.plusDays(45);
    private Set<Dev> devsInscritos = new HashSet<>(); // Composição
    private Set<Conteudo> conteudos = new LinkedHashSet<>(); // Composição

    // Encapsulamento: getters e setters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public LocalDate getDataInicial() {
        return dataInicial;
    }

    public LocalDate getDataFinal() {
        return dataFinal;
    }

    public Set<Dev> getDevsInscritos() {
        return devsInscritos;
    }

    public Set<Conteudo> getConteudos() {
        return conteudos;
    }

    public void setConteudos(Set<Conteudo> conteudos) {
        this.conteudos = conteudos;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Bootcamp bootcamp = (Bootcamp) o;
        return Objects.equals(nome, bootcamp.nome);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome);
    }

    @Override
    public String toString() {
        return nome;
    }
}

// Interface gráfica
public class BootcampPOO extends JFrame {
    private List<Bootcamp> bootcamps = new ArrayList<>();
    private List<Dev> devs = new ArrayList<>();
    private List<Conteudo> conteudos = new ArrayList<>();
    
    private JTabbedPane tabbedPane;
    private JTable bootcampTable, devTable, conteudoTable;
    private DefaultTableModel bootcampModel, devModel, conteudoModel;
    
    public BootcampPOO() {
        setTitle("Sistema de Gerenciamento de Bootcamp - Aprenda POO na Prática");
        setSize(900, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Inicializar alguns dados de exemplo
        inicializarDadosExemplo();
        
        // Criar a interface
        criarInterface();
        
        // Atualizar tabelas
        atualizarTabelas();
    }
    
    private void inicializarDadosExemplo() {
        // Criar alguns cursos
        Curso curso1 = new Curso();
        curso1.setTitulo("Java Básico");
        curso1.setDescricao("Introdução à linguagem Java");
        curso1.setCargaHoraria(8);
        
        Curso curso2 = new Curso();
        curso2.setTitulo("Java Avançado");
        curso2.setDescricao("Tópicos avançados de Java");
        curso2.setCargaHoraria(12);
        
        Curso curso3 = new Curso();
        curso3.setTitulo("Programação Orientada a Objetos");
        curso3.setDescricao("Princípios de POO: Abstração, Encapsulamento, Herança e Polimorfismo");
        curso3.setCargaHoraria(10);
        
        // Criar algumas mentorias
        Mentoria mentoria1 = new Mentoria();
        mentoria1.setTitulo("Mentoria de Carreira");
        mentoria1.setDescricao("Como planejar sua carreira em TI");
        mentoria1.setData(LocalDate.now().plusDays(7));
        
        Mentoria mentoria2 = new Mentoria();
        mentoria2.setTitulo("Mentoria Técnica");
        mentoria2.setDescricao("Resolução de problemas técnicos");
        mentoria2.setData(LocalDate.now().plusDays(14));
        
        conteudos.add(curso1);
        conteudos.add(curso2);
        conteudos.add(curso3);
        conteudos.add(mentoria1);
        conteudos.add(mentoria2);
        
        // Criar bootcamps
        Bootcamp bootcamp1 = new Bootcamp();
        bootcamp1.setNome("Bootcamp Java Developer");
        bootcamp1.setDescricao("Formação completa em Java");
        bootcamp1.getConteudos().add(curso1);
        bootcamp1.getConteudos().add(curso2);
        bootcamp1.getConteudos().add(curso3);
        bootcamp1.getConteudos().add(mentoria1);
        
        Bootcamp bootcamp2 = new Bootcamp();
        bootcamp2.setNome("Bootcamp Web Developer");
        bootcamp2.setDescricao("Formação em desenvolvimento web");
        bootcamp2.getConteudos().add(curso1);
        bootcamp2.getConteudos().add(mentoria2);
        
        bootcamps.add(bootcamp1);
        bootcamps.add(bootcamp2);
        
        // Criar desenvolvedores
        Dev dev1 = new Dev();
        dev1.setNome("João Silva");
        
        Dev dev2 = new Dev();
        dev2.setNome("Maria Santos");
        
        Dev dev3 = new Dev();
        dev3.setNome("Carlos Oliveira");
        
        devs.add(dev1);
        devs.add(dev2);
        devs.add(dev3);
        
        // Inscrever desenvolvedores em bootcamps
        dev1.inscreverBootcamp(bootcamp1);
        dev2.inscreverBootcamp(bootcamp2);
        dev3.inscreverBootcamp(bootcamp1);
        
        // Simular progressão
        dev1.progredir();
        dev1.progredir();
        dev3.progredir();
    }
    
    private void criarInterface() {
        // Painel principal com abas
        tabbedPane = new JTabbedPane();
        
        // Painel de Bootcamps
        JPanel bootcampPanel = criarPainelBootcamp();
        tabbedPane.addTab("Bootcamps", bootcampPanel);
        
        // Painel de Desenvolvedores
        JPanel devPanel = criarPainelDev();
        tabbedPane.addTab("Desenvolvedores", devPanel);
        
        // Painel de Conteúdos
        JPanel conteudoPanel = criarPainelConteudo();
        tabbedPane.addTab("Conteúdos", conteudoPanel);
        
        // Painel de Conceitos POO
        JPanel pooPanel = criarPainelPOO();
        tabbedPane.addTab("Conceitos POO", pooPanel);
        
        add(tabbedPane);
    }
    
    private JPanel criarPainelBootcamp() {
        JPanel panel = new JPanel(new BorderLayout());
        
        // Tabela de bootcamps
        bootcampModel = new DefaultTableModel(new Object[]{"Nome", "Descrição", "Data Inicial", "Data Final", "Conteúdos", "Devs Inscritos"}, 0);
        bootcampTable = new JTable(bootcampModel);
        panel.add(new JScrollPane(bootcampTable), BorderLayout.CENTER);
        
        // Painel de botões
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton btnAddBootcamp = new JButton("Adicionar Bootcamp");
        JButton btnRemoverBootcamp = new JButton("Remover Bootcamp");
        JButton btnDetalhesBootcamp = new JButton("Ver Detalhes");
        
        buttonPanel.add(btnAddBootcamp);
        buttonPanel.add(btnRemoverBootcamp);
        buttonPanel.add(btnDetalhesBootcamp);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        // Configurar ouvintes de eventos
        btnAddBootcamp.addActionListener(e -> adicionarBootcamp());
        btnDetalhesBootcamp.addActionListener(e -> mostrarDetalhesBootcamp());
        
        return panel;
    }
    
    private JPanel criarPainelDev() {
        JPanel panel = new JPanel(new BorderLayout());
        
        // Tabela de desenvolvedores
        devModel = new DefaultTableModel(new Object[]{"Nome", "XP Total", "Conteúdos Inscritos", "Conteúdos Concluídos"}, 0);
        devTable = new JTable(devModel);
        panel.add(new JScrollPane(devTable), BorderLayout.CENTER);
        
        // Painel de botões
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton btnAddDev = new JButton("Adicionar Dev");
        JButton btnRemoverDev = new JButton("Remover Dev");
        JButton btnProgredir = new JButton("Progredir");
        JButton btnInscrever = new JButton("Inscrever em Bootcamp");
        
        buttonPanel.add(btnAddDev);
        buttonPanel.add(btnRemoverDev);
        buttonPanel.add(btnProgredir);
        buttonPanel.add(btnInscrever);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        // Configurar ouvintes de eventos
        btnAddDev.addActionListener(e -> adicionarDev());
        btnProgredir.addActionListener(e -> progredirDev());
        btnInscrever.addActionListener(e -> inscreverDevBootcamp());
        
        return panel;
    }
    
    private JPanel criarPainelConteudo() {
        JPanel panel = new JPanel(new BorderLayout());
        
        // Tabela de conteúdos
        conteudoModel = new DefaultTableModel(new Object[]{"Tipo", "Título", "Descrição", "Carga Horária/Data", "XP"}, 0);
        conteudoTable = new JTable(conteudoModel);
        panel.add(new JScrollPane(conteudoTable), BorderLayout.CENTER);
        
        // Painel de botões
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton btnAddCurso = new JButton("Adicionar Curso");
        JButton btnAddMentoria = new JButton("Adicionar Mentoria");
        JButton btnRemoverConteudo = new JButton("Remover Conteúdo");
        
        buttonPanel.add(btnAddCurso);
        buttonPanel.add(btnAddMentoria);
        buttonPanel.add(btnRemoverConteudo);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        // Configurar ouvintes de eventos
        btnAddCurso.addActionListener(e -> adicionarCurso());
        btnAddMentoria.addActionListener(e -> adicionarMentoria());
        
        return panel;
    }
    
    private JPanel criarPainelPOO() {
        JPanel panel = new JPanel(new BorderLayout());
        JTextArea textArea = new JTextArea();
        textArea.setEditable(false);
        textArea.setFont(new Font("Arial", Font.PLAIN, 14));
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        
        String textoPOO = "CONCEITOS DE PROGRAMAÇÃO ORIENTADA A OBJETOS (POO)\n\n" +
                "ABSTRAÇÃO:\n" +
                "   Habilidade de concentrar-se nos aspectos essenciais de um domínio, ignorando características menos importantes.\n\n" +
                "ENCAPSULAMENTO:\n" +
                "   Significa esconder a implementação dos objetos, expondo apenas interfaces seguras.\n\n" +
                "HERANÇA:\n" +
                "   Permite que uma classe herde atributos e métodos de outra classe.\n\n" +
                "POLIMORFISMO:\n" +
                "   Capacidade de um objeto ser referenciado de várias formas ou ter vários comportamentos.\n\n" +
                "EXEMPLOS NO SISTEMA:\n" +
                "   - Conteudo é uma classe abstrata (Abstração)\n" +
                "   - Atributos privados com getters/setters (Encapsulamento)\n" +
                "   - Curso e Mentoria herdam de Conteudo (Herança)\n" +
                "   - calcularXp() tem implementações diferentes (Polimorfismo)";
        
        textArea.setText(textoPOO);
        panel.add(new JScrollPane(textArea), BorderLayout.CENTER);
        
        return panel;
    }
    
    private void atualizarTabelas() {
        // Atualizar tabela de bootcamps
        bootcampModel.setRowCount(0);
        for (Bootcamp b : bootcamps) {
            bootcampModel.addRow(new Object[]{
                b.getNome(),
                b.getDescricao(),
                b.getDataInicial(),
                b.getDataFinal(),
                b.getConteudos().size() + " conteúdos",
                b.getDevsInscritos().size() + " devs"
            });
        }
        
        // Atualizar tabela de desenvolvedores
        devModel.setRowCount(0);
        for (Dev d : devs) {
            devModel.addRow(new Object[]{
                d.getNome(),
                String.format("%.2f XP", d.calcularTotalXp()),
                d.getConteudosInscritos().size() + " conteúdos",
                d.getConteudosConcluidos().size() + " conteúdos"
            });
        }
        
        // Atualizar tabela de conteúdos
        conteudoModel.setRowCount(0);
        for (Conteudo c : conteudos) {
            if (c instanceof Curso) {
                Curso curso = (Curso) c;
                conteudoModel.addRow(new Object[]{
                    "Curso",
                    curso.getTitulo(),
                    curso.getDescricao(),
                    curso.getCargaHoraria() + "h",
                    String.format("%.2f XP", curso.calcularXp())
                });
            } else if (c instanceof Mentoria) {
                Mentoria mentoria = (Mentoria) c;
                conteudoModel.addRow(new Object[]{
                    "Mentoria",
                    mentoria.getTitulo(),
                    mentoria.getDescricao(),
                    mentoria.getData(),
                    String.format("%.2f XP", mentoria.calcularXp())
                });
            }
        }
    }
    
    private void adicionarBootcamp() {
        JTextField nomeField = new JTextField();
        JTextField descField = new JTextField();
        
        Object[] message = {
            "Nome:", nomeField,
            "Descrição:", descField
        };
        
        int option = JOptionPane.showConfirmDialog(this, message, "Adicionar Bootcamp", JOptionPane.OK_CANCEL_OPTION);
        
        if (option == JOptionPane.OK_OPTION && !nomeField.getText().trim().isEmpty()) {
            Bootcamp bootcamp = new Bootcamp();
            bootcamp.setNome(nomeField.getText());
            bootcamp.setDescricao(descField.getText());
            
            // Selecionar conteúdos para o bootcamp
            List<Conteudo> selecionados = selecionarConteudos();
            bootcamp.getConteudos().addAll(selecionados);
            
            bootcamps.add(bootcamp);
            atualizarTabelas();
            JOptionPane.showMessageDialog(this, "Bootcamp adicionado com sucesso!");
        }
    }
    
    private void adicionarDev() {
        JTextField nomeField = new JTextField();
        
        Object[] message = {
            "Nome:", nomeField
        };
        
        int option = JOptionPane.showConfirmDialog(this, message, "Adicionar Desenvolvedor", JOptionPane.OK_CANCEL_OPTION);
        
        if (option == JOptionPane.OK_OPTION && !nomeField.getText().trim().isEmpty()) {
            Dev dev = new Dev();
            dev.setNome(nomeField.getText());
            
            devs.add(dev);
            atualizarTabelas();
            JOptionPane.showMessageDialog(this, "Desenvolvedor adicionado com sucesso!");
        }
    }
    
    private void inscreverDevBootcamp() {
        if (devs.isEmpty() || bootcamps.isEmpty()) {
            JOptionPane.showMessageDialog(this, "É necessário ter desenvolvedores e bootcamps cadastrados!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        Dev devSelecionado = (Dev) JOptionPane.showInputDialog(
            this,
            "Selecione o desenvolvedor:",
            "Inscrição em Bootcamp",
            JOptionPane.QUESTION_MESSAGE,
            null,
            devs.toArray(),
            devs.get(0)
        );
        
        if (devSelecionado != null) {
            Bootcamp bootcampSelecionado = (Bootcamp) JOptionPane.showInputDialog(
                this,
                "Selecione o bootcamp:",
                "Inscrição em Bootcamp",
                JOptionPane.QUESTION_MESSAGE,
                null,
                bootcamps.toArray(),
                bootcamps.get(0)
            );
            
            if (bootcampSelecionado != null) {
                devSelecionado.inscreverBootcamp(bootcampSelecionado);
                atualizarTabelas();
                JOptionPane.showMessageDialog(this, devSelecionado.getNome() + " inscrito no bootcamp " + bootcampSelecionado.getNome());
            }
        }
    }
    
    private void adicionarCurso() {
        JTextField tituloField = new JTextField();
        JTextField descField = new JTextField();
        JTextField cargaField = new JTextField();
        
        Object[] message = {
            "Título:", tituloField,
            "Descrição:", descField,
            "Carga Horária:", cargaField
        };
        
        int option = JOptionPane.showConfirmDialog(this, message, "Adicionar Curso", JOptionPane.OK_CANCEL_OPTION);
        
        if (option == JOptionPane.OK_OPTION && !tituloField.getText().trim().isEmpty()) {
            try {
                Curso curso = new Curso();
                curso.setTitulo(tituloField.getText());
                curso.setDescricao(descField.getText());
                curso.setCargaHoraria(Integer.parseInt(cargaField.getText()));
                
                conteudos.add(curso);
                atualizarTabelas();
                JOptionPane.showMessageDialog(this, "Curso adicionado com sucesso!");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Carga horária deve ser um número válido!", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void adicionarMentoria() {
        JTextField tituloField = new JTextField();
        JTextField descField = new JTextField();
        JTextField dataField = new JTextField(LocalDate.now().plusDays(7).toString());
        
        Object[] message = {
            "Título:", tituloField,
            "Descrição:", descField,
            "Data (YYYY-MM-DD):", dataField
        };
        
        int option = JOptionPane.showConfirmDialog(this, message, "Adicionar Mentoria", JOptionPane.OK_CANCEL_OPTION);
        
        if (option == JOptionPane.OK_OPTION && !tituloField.getText().trim().isEmpty()) {
            try {
                Mentoria mentoria = new Mentoria();
                mentoria.setTitulo(tituloField.getText());
                mentoria.setDescricao(descField.getText());
                mentoria.setData(LocalDate.parse(dataField.getText()));
                
                conteudos.add(mentoria);
                atualizarTabelas();
                JOptionPane.showMessageDialog(this, "Mentoria adicionada com sucesso!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Data deve estar no formato YYYY-MM-DD!", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void progredirDev() {
        if (devs.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Não há desenvolvedores cadastrados!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        Dev devSelecionado = (Dev) JOptionPane.showInputDialog(
            this,
            "Selecione o desenvolvedor:",
            "Progressão",
            JOptionPane.QUESTION_MESSAGE,
            null,
            devs.toArray(),
            devs.get(0)
        );
        
        if (devSelecionado != null) {
            if (devSelecionado.getConteudosInscritos().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Este desenvolvedor não tem conteúdos inscritos!", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            devSelecionado.progredir();
            atualizarTabelas();
            JOptionPane.showMessageDialog(this, "Progressão registrada para " + devSelecionado.getNome() + 
                "\nXP Total: " + String.format("%.2f", devSelecionado.calcularTotalXp()));
        }
    }
    
    private void mostrarDetalhesBootcamp() {
        if (bootcamps.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Não há bootcamps cadastrados!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        Bootcamp bootcampSelecionado = (Bootcamp) JOptionPane.showInputDialog(
            this,
            "Selecione o bootcamp:",
            "Detalhes do Bootcamp",
            JOptionPane.QUESTION_MESSAGE,
            null,
            bootcamps.toArray(),
            bootcamps.get(0)
        );
        
        if (bootcampSelecionado != null) {
            StringBuilder detalhes = new StringBuilder();
            detalhes.append("Nome: ").append(bootcampSelecionado.getNome()).append("\n");
            detalhes.append("Descrição: ").append(bootcampSelecionado.getDescricao()).append("\n");
            detalhes.append("Data Inicial: ").append(bootcampSelecionado.getDataInicial()).append("\n");
            detalhes.append("Data Final: ").append(bootcampSelecionado.getDataFinal()).append("\n\n");
            
            detalhes.append("Conteúdos (").append(bootcampSelecionado.getConteudos().size()).append("):\n");
            for (Conteudo c : bootcampSelecionado.getConteudos()) {
                if (c instanceof Curso) {
                    Curso curso = (Curso) c;
                    detalhes.append(" - Curso: ").append(curso.getTitulo()).append(" (").append(curso.getCargaHoraria()).append("h) - XP: ").append(String.format("%.2f", curso.calcularXp())).append("\n");
                } else if (c instanceof Mentoria) {
                    Mentoria mentoria = (Mentoria) c;
                    detalhes.append(" - Mentoria: ").append(mentoria.getTitulo()).append(" (").append(mentoria.getData()).append(") - XP: ").append(String.format("%.2f", mentoria.calcularXp())).append("\n");
                }
            }
            
            detalhes.append("\nDesenvolvedores Inscritos (").append(bootcampSelecionado.getDevsInscritos().size()).append("):\n");
            for (Dev d : bootcampSelecionado.getDevsInscritos()) {
                detalhes.append(" - ").append(d.getNome()).append(" (XP: ").append(String.format("%.2f", d.calcularTotalXp())).append(")\n");
            }
            
            JTextArea textArea = new JTextArea(detalhes.toString());
            textArea.setEditable(false);
            JScrollPane scrollPane = new JScrollPane(textArea);
            scrollPane.setPreferredSize(new Dimension(500, 400));
            
            JOptionPane.showMessageDialog(this, scrollPane, "Detalhes do Bootcamp", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private List<Conteudo> selecionarConteudos() {
        if (conteudos.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Não há conteúdos cadastrados!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return new ArrayList<>();
        }
        
        JPanel panel = new JPanel(new BorderLayout());
        JList<Conteudo> list = new JList<>(conteudos.toArray(new Conteudo[0]));
        list.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        panel.add(new JScrollPane(list), BorderLayout.CENTER);
        
        int result = JOptionPane.showConfirmDialog(this, panel, "Selecionar Conteúdos", JOptionPane.OK_CANCEL_OPTION);
        
        if (result == JOptionPane.OK_OPTION) {
            return list.getSelectedValuesList();
        }
        
        return new ArrayList<>();
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            
            BootcampPOO app = new BootcampPOO();
            app.setVisible(true);
        });
    }
}
import com.orientacaoobjetos.entity.Professor;

public class OrientacaoAObjeto {
    public static void main(String[] args) {

        Professor professor1 = new Professor();

        professor1.nome = "João";
        professor1.escola = "EBAC";
        professor1.idade = 30;
        professor1.materia = "Java";
        Professor.quantidadeProfessores = Professor.quantidadeProfessores + 1;

        System.out.println(professor1);

        professor1.lecionarMateria();
        professor1.finalizarMateria();
        System.out.println();

        Professor professor2 = new Professor();

        professor2.nome = "Eduardo";
        professor2.escola = "EBAC";
        professor2.idade = 25;
        professor2.materia = "Banco de dados";
        Professor.quantidadeProfessores = Professor.quantidadeProfessores + 1;

        System.out.println(professor2);

        professor2.lecionarMateria();
        professor2.finalizarMateria();
        System.out.println();

        System.out.println(Professor.mostrarQuantidade());

        System.out.println("Quantidade de professores: " + Professor.quantidadeProfessores);

    }
}

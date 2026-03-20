package cts.s02.principii_clean_code.readers;

import cts.s02.principii_clean_code.clase.Aplicant;
import cts.s02.principii_clean_code.clase.Student;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public abstract class AplicantReader {

    public void citireAplicant(Scanner input, Aplicant aplicant) {
        input.useDelimiter(",|\n");
        List<Student> studenti = new ArrayList<Student>();

        while (input.hasNext()) {
            String nume = input.next();
            String prenume = (input.next());
            int varsta = input.nextInt();
            int punctaj = input.nextInt();
            int numarProiecte = input.nextInt();
            String[] denumiriProiecte = new String[5];
            for (int i = 0; i < numarProiecte; i++)
                denumiriProiecte[i] = input.next();
            int an_studii = input.nextInt();
            String facultate = (input.next());
            Student s = new Student(nume, prenume, varsta, punctaj, numarProiecte, denumiriProiecte, facultate, an_studii);
            studenti.add(s);
            aplicant.setNume(nume);
            aplicant.setPrenume(prenume);
            aplicant.setPunctaj(punctaj);
            aplicant.setVarsta(varsta);
            aplicant.setNumarProiecte(numarProiecte, denumiriProiecte);
        }
        input.close();
    }

    public abstract void citireAplicant();

}

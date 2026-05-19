package com.example.empresa;

import com.example.empresa.dominio.Departamento;
import com.example.empresa.dominio.Empleado;
import com.example.empresa.repositorio.DepartamentoRepositorio;
import com.example.empresa.repositorio.EmpleadoRepositorio;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final DepartamentoRepositorio departamentoRepositorio;
    private final EmpleadoRepositorio empleadoRepositorio;

    public DataLoader(DepartamentoRepositorio departamentoRepositorio,
                      EmpleadoRepositorio empleadoRepositorio) {

        this.departamentoRepositorio = departamentoRepositorio;
        this.empleadoRepositorio = empleadoRepositorio;
    }

    @Override
    public void run(String... args) {

        Departamento informatica =
                departamentoRepositorio.save(
                        new Departamento("Informática"));

        Departamento radio =
                departamentoRepositorio.save(
                        new Departamento("Radio"));

        empleadoRepositorio.save(
                new Empleado(
                        "Juan",
                        "Programador",
                        2500.0,
                        "Aula Informática 1",
                        informatica));

        empleadoRepositorio.save(
                new Empleado(
                        "Lucía",
                        "Técnica de Sistemas",
                        2400.0,
                        "Aula Informática 2",
                        informatica));

        empleadoRepositorio.save(
                new Empleado(
                        "Mario",
                        "Administrador de Redes",
                        2600.0,
                        "Servidor Central",
                        informatica));

        empleadoRepositorio.save(
                new Empleado(
                        "Sergio",
                        "Locutor",
                        2300.0,
                        "Estudio Radio A",
                        radio));

        empleadoRepositorio.save(
                new Empleado(
                        "Laura",
                        "Editora de Audio",
                        2200.0,
                        "Sala de Edición",
                        radio));

        empleadoRepositorio.save(
                new Empleado(
                        "Carlos",
                        "Guionista",
                        2100.0,
                        "Oficina Creativa",
                        radio));

        System.out.println("Se pudo");
    }
}
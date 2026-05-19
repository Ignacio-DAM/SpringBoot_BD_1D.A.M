package com.example.empresa.servicio;

import com.example.empresa.dominio.Empleado;
import com.example.empresa.repositorio.EmpleadoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpleadoServicio {

    @Autowired
    private EmpleadoRepositorio empleadoRepositorio;

    public List<Empleado> obtenerTodos() {
        return empleadoRepositorio.findAll();
    }

    public Empleado guardarEmpleado(Empleado empleado) {
        return empleadoRepositorio.save(empleado);
    }

    public Empleado actualizarEmpleado(Long id, Empleado empleadoActualizado) {

        Empleado empleado = empleadoRepositorio.findById(id).orElse(null);

        if (empleado != null) {

            empleado.setNombre(empleadoActualizado.getNombre());
            empleado.setPuesto(empleadoActualizado.getPuesto());
            empleado.setSalario(empleadoActualizado.getSalario());
            empleado.setApartamento(empleadoActualizado.getApartamento());
            empleado.setDepartamento(empleadoActualizado.getDepartamento());

            return empleadoRepositorio.save(empleado);
        }

        return null;
    }

    public void eliminarEmpleado(Long id) {
        empleadoRepositorio.deleteById(id);
    }
}
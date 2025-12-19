package com.aluracursos.DragonBallApi_Spring.service;

public interface IConvierteDatos {
    <T> T convierteDatos(String json, Class<T> clase);
}
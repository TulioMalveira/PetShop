package com.example.petshop.demo.config;

import com.example.petshop.demo.entity.Pet;
import com.example.petshop.demo.entity.Cliente;
import com.example.petshop.demo.repository.PetRepository;
import com.example.petshop.demo.repository.ClienteRepository;
import org.springframework.context.annotation.Configuration;
import org.springframework.format.FormatterRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.core.convert.converter.Converter;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    private final PetRepository petRepository;
    private final ClienteRepository clienteRepository;

    public WebConfig(PetRepository petRepository, ClienteRepository clienteRepository) {
        this.petRepository = petRepository;
        this.clienteRepository = clienteRepository;
    }

    @Override
    public void addFormatters(FormatterRegistry registry) {
        // Converte o ID do select para objeto Pet
        registry.addConverter(new Converter<String, Pet>() {
            @Override
            public Pet convert(String id) {
                if (id == null || id.isBlank()) return null;
                return petRepository.findById(Long.parseLong(id)).orElse(null);
            }
        });

        // Converte o ID do select para objeto Cliente
        registry.addConverter(new Converter<String, Cliente>() {
            @Override
            public Cliente convert(String id) {
                if (id == null || id.isBlank()) return null;
                return clienteRepository.findById(Long.parseLong(id)).orElse(null);
            }
        });
    }
}
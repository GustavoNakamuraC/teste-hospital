package com.hospital.ControleHospital.infrastructure.dataprovider;

import com.hospital.ControleHospital.domain.Quarto;
import com.hospital.ControleHospital.domain.Status;
import com.hospital.ControleHospital.infrastructure.entity.QuartoEntity;
import com.hospital.ControleHospital.infrastructure.exception.DataProviderException;
import com.hospital.ControleHospital.infrastructure.repository.QuartoRepository;
import com.hospital.ControleHospital.mapper.QuartoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class QuartoDataProvider {

    @Autowired
    private QuartoRepository repository;

    public Quarto salvar(Quarto quarto){

        QuartoEntity quartoEntity = QuartoMapper.domainParaEntity(quarto);

        try {
            quartoEntity = repository.save(quartoEntity);
        } catch (Exception e){
            throw new DataProviderException("Erro ao salvar quarto");
        }

        return QuartoMapper.entityParaDomain(quartoEntity);
    }

    public List<Quarto> consultarTodosPorEspecialidade(String alaEspecialidade){

        List<QuartoEntity> quartoEntityList;

        try {
            quartoEntityList = repository.findAllByAlaEspecialidade(alaEspecialidade);
        } catch (Exception e){
            throw new DataProviderException("Erro ao consultar quartos por especialidade");
        }

        return quartoEntityList.stream().map(QuartoMapper::entityParaDomain).toList();
    }

    public List<Quarto> consultarTodosQuartosLiberados() {

        List<QuartoEntity> quartoEntityList;

        try {
            quartoEntityList = repository.findAllByStatus(Status.LIBERADO);
        } catch (Exception e) {
            throw new DataProviderException("Erro ao consultar quartos liberados");
        }

        return quartoEntityList.stream().map(QuartoMapper::entityParaDomain).toList();
    }
}

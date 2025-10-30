package com.hospital.ControleHospital.infrastructure.dataprovider;

import com.hospital.ControleHospital.domain.Quarto;
import com.hospital.ControleHospital.domain.Status;
import com.hospital.ControleHospital.infrastructure.entity.QuartoEntity;
import com.hospital.ControleHospital.infrastructure.exception.DataProviderException;
import com.hospital.ControleHospital.infrastructure.repository.QuartoRepository;
import com.hospital.ControleHospital.mapper.QuartoMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class QuartoDataProvider {
    private final QuartoRepository repository;

    public Quarto salvar(Quarto quarto){

        QuartoEntity quartoEntity = QuartoMapper.domainParaEntity(quarto);

        try {
            quartoEntity = repository.save(quartoEntity);
        } catch (Exception e){
            log.error("Erro ao salvar quarto: {}", e.getMessage());
            throw new DataProviderException("Erro ao salvar quarto", e);
        }

        return QuartoMapper.entityParaDomain(quartoEntity);
    }

    public List<Quarto> consultarTodosPorEspecialidade(String alaEspecialidade){

        List<QuartoEntity> quartoEntityList;

        try {
            quartoEntityList = repository.findAllByAlaEspecialidade(alaEspecialidade);
        } catch (Exception e){
            log.error("Erro ao consultar quartos por especialidade: {}", e.getMessage());
            throw new DataProviderException("Erro ao consultar quartos por especialidade", e);
        }

        return quartoEntityList.stream().map(QuartoMapper::entityParaDomain).toList();
    }

    public List<Quarto> consultarTodosLiberados() {

        List<QuartoEntity> quartoEntityList;

        try {
            quartoEntityList = repository.findAllByStatus(Status.LIBERADO);
        } catch (Exception e) {
            log.error("Erro ao consultar quartos liberados: {}", e.getMessage());
            throw new DataProviderException("Erro ao consultar quartos liberados", e);
        }

        return quartoEntityList.stream().map(QuartoMapper::entityParaDomain).toList();
    }
}

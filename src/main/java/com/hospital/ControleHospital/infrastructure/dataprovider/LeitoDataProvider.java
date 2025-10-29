package com.hospital.ControleHospital.infrastructure.dataprovider;

import com.hospital.ControleHospital.domain.Leito;
import com.hospital.ControleHospital.domain.Status;
import com.hospital.ControleHospital.infrastructure.entity.LeitoEntity;
import com.hospital.ControleHospital.infrastructure.exception.DataProviderException;
import com.hospital.ControleHospital.infrastructure.repository.LeitoRepository;
import com.hospital.ControleHospital.mapper.LeitoMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class LeitoDataProvider {

    private static final Logger log = LoggerFactory.getLogger(LeitoDataProvider.class);

    @Autowired
    private LeitoRepository repository;

    public Leito salvar(Leito leito){

        LeitoEntity leitoEntity = LeitoMapper.domainParaEntity(leito);

        try {
            leitoEntity = repository.save(leitoEntity);
        } catch (Exception e) {
            log.error("Erro ao salvar leito. {}", e.getMessage());
            throw new DataProviderException("Erro ao salvar Leito", e);
        }

        return LeitoMapper.entityParaDomain(leitoEntity);
    }

    public Optional<Leito> consultarPorPacienteId(Long idPaciente) {

        Optional<LeitoEntity> leitoOptional;

        try {
            leitoOptional = repository.findByPacienteId(idPaciente);
        } catch (Exception e) {
            log.error("Erro ao consultar leito por paciente. {}", e.getMessage());
            throw new DataProviderException("Erro ao consultar leito ocupado por paciente.", e);
        }

        return leitoOptional.map(LeitoMapper::entityParaDomain);
    }

    public List<Leito> consultarTodos() {

        List<LeitoEntity> leitoEntityList;

        try {
            leitoEntityList = repository.findAll();
        } catch (Exception e) {
            log.error("Erro ao consultar todos os leitos. {}", e.getMessage());
            throw new DataProviderException("Erro ao consultar todos os leitos.", e);
        }

        return leitoEntityList.stream().map(LeitoMapper::entityParaDomain).toList();
    }

    public List<Leito> consultarTodosLivresPorEspecialidade(String alaEspecialidade) {

        List<LeitoEntity> leitoEntityList;

        try {
            leitoEntityList = repository.findAllByStatusAndQuartoAlaEspecialidade(Status.LIBERADO, alaEspecialidade);
        } catch (Exception e) {
            log.error("Erro ao consultar leitos livres por especialidade. {}", e.getMessage());
            throw new DataProviderException("Erro ao consultar Leito disponivel.", e);
        }

        return leitoEntityList.stream().map(LeitoMapper::entityParaDomain).toList();
    }

    public List<Leito> consultarTodosPorQuartoId(Long idQuarto) {

        List<LeitoEntity> leitoEntityList;

        try {
            leitoEntityList = repository.findAllByQuartoId(idQuarto);
        } catch (Exception e) {
            log.error("Erro ao consultar leitos por quarto. {}", e.getMessage());
            throw new DataProviderException("Erro ao consultar leito por quarto.", e);
        }

        return leitoEntityList.stream().map(LeitoMapper::entityParaDomain).toList();
    }
}

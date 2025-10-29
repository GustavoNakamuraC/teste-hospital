package com.hospital.ControleHospital.infrastructure.dataprovider;

import com.hospital.ControleHospital.domain.Leito;
import com.hospital.ControleHospital.domain.Status;
import com.hospital.ControleHospital.infrastructure.entity.LeitoEntity;
import com.hospital.ControleHospital.infrastructure.exception.DataProviderException;
import com.hospital.ControleHospital.infrastructure.repository.LeitoRepository;
import com.hospital.ControleHospital.mapper.LeitoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class LeitoDataProvider {

    @Autowired
    private LeitoRepository repository;

    public Leito salvar(Leito leito){

        LeitoEntity leitoEntity = LeitoMapper.domainParaEntity(leito);

        try {
            leitoEntity = repository.save(leitoEntity);
        } catch (Exception e) {
            throw new DataProviderException("Erro ao salvar Leito");
        }

        return LeitoMapper.entityParaDomain(leitoEntity);
    }

    public List<Leito> consultarLivresPorEspecialidade(String alaEspecialidade) {

        List<LeitoEntity> leitoEntityList;

        try {
            leitoEntityList = repository.findAllByStatusAndQuartoAlaEspecialidade(Status.LIBERADO, alaEspecialidade);
        } catch (Exception e) {
            throw new DataProviderException("Erro ao consultar Leito disponivel.");
        }

        return leitoEntityList.stream().map(LeitoMapper::entityParaDomain).toList();
    }

    public Optional<Leito> consultarPorPacienteId(Long idPaciente) {

        Optional<LeitoEntity> leitoOptional;

        try {
            leitoOptional = repository.findByPacienteId(idPaciente);
        } catch (Exception e) {
            throw new DataProviderException("Erro ao consultar leito ocupado por paciente.");
        }

        return leitoOptional.map(LeitoMapper::entityParaDomain);
    }

    public List<Leito> consultarTodos() {

        List<LeitoEntity> leitoEntityList;

        try {
            leitoEntityList = repository.findAll();
        } catch (Exception e) {
            throw new DataProviderException("Erro ao consultar todos os leitos.");
        }

        return leitoEntityList.stream().map(LeitoMapper::entityParaDomain).toList();
    }

    public List<Leito> consultarLeitosPorQuarto(Long idQuarto) {

        List<LeitoEntity> leitoEntityList;

        try {
            leitoEntityList = repository.findAllByQuartoId(idQuarto);
        } catch (Exception e) {
            throw new DataProviderException("Erro ao consultar leito por quarto.");
        }

        return leitoEntityList.stream().map(LeitoMapper::entityParaDomain).toList();
    }
}

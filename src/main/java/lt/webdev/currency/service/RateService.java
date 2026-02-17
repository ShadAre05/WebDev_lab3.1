package lt.webdev.currency.service;

import lt.webdev.currency.dao.JpaRateDao;

import lt.webdev.currency.entity.CurrencyRate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class RateService {

    private final JpaRateDao dao;

    public RateService(JpaRateDao dao) {
        this.dao = dao;
    }

    @Transactional(readOnly = true)
    public List<CurrencyRate> getAll() {
        return dao.findAll();
    }

    @Transactional(readOnly = true)
    public CurrencyRate getById(Long id) {
        return dao.findById(id);
    }

    @Transactional
    public void create(CurrencyRate rate) {
        dao.save(rate);
    }

    @Transactional
    public void update(CurrencyRate rate) {
        dao.update(rate);
    }

    @Transactional
    public void delete(Long id) {
        dao.delete(id);
    }
}

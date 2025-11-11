package finance.repository;

import finance.domain.BankAccount;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
@Primary
public class CachedRepositoryProxy implements BankAccountRepository {
    private final BankAccountRepository realRepository;
    private final ConcurrentHashMap<Long, BankAccount> cache = new ConcurrentHashMap<>();
    private boolean cacheLoaded = false;

    public CachedRepositoryProxy(BankAccountRepository realRepository) {
        this.realRepository = realRepository;
    }

    private void ensureCacheLoaded() {
        if (!cacheLoaded) {
            synchronized (this) {
                if (!cacheLoaded) {
                    realRepository.findAll().forEach(account ->
                            cache.put(account.getId(), account));
                    cacheLoaded = true;
                    System.out.println("В кэш загружено " + cache.size() + " счетов");
                }
            }
        }
    }

    @Override
    public BankAccount save(BankAccount account) {
        ensureCacheLoaded();

        BankAccount savedAccount = realRepository.save(account);
        cache.put(savedAccount.getId(), savedAccount);
        System.out.println("Счёт сохранен в кэш: " + savedAccount.getId());

        return savedAccount;
    }

    @Override
    public Optional<BankAccount> findById(Long id) {
        ensureCacheLoaded();

        BankAccount account = cache.get(id);
        if (account != null) {
            System.out.println("Счёт найден в кэше: " + id);
            return Optional.of(account);
        }

        Optional<BankAccount> realAccount = realRepository.findById(id);
        realAccount.ifPresent(acc -> cache.put(id, acc));

        return realAccount;
    }

    @Override
    public List<BankAccount> findAll() {
        ensureCacheLoaded();
        System.out.println("Возвращаю все счета из кэша");
        return List.copyOf(cache.values());
    }

    @Override
    public void delete(Long id) {
        ensureCacheLoaded();

        realRepository.delete(id);
        cache.remove(id);
        System.out.println("Счёт удален из кэша: " + id);
    }

    @Override
    public boolean existsById(Long id) {
        ensureCacheLoaded();
        return cache.containsKey(id) || realRepository.existsById(id);
    }

    public void clearCache() {
        cache.clear();
        cacheLoaded = false;
        System.out.println("Кэш очищен");
    }
}
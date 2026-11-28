package net.benfro.balthasar.adapter.out.persistence.replyset;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

/**
 * Panache stays inside the adapter. Repository style, not active record,
 * so the entity has no static persistence methods to leak.
 */
@ApplicationScoped
class ReplySetJpaRepository implements PanacheRepositoryBase<ReplySetEntity, Long> {
}

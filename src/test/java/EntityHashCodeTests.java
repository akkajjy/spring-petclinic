import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;


class EntityHashCodeTests {

	static class E {
		Integer id;
		@Override public boolean equals(Object o) { return o instanceof E e && id != null && id.equals(e.id); }
		@Override public int hashCode() { return Objects.hashCode(id); }
	}

	@Test
	void entityGetsLostInHashSetAfterIdAssigned() {
		Set<E> set = new HashSet<>();
		E e = new E();
		set.add(e);
		e.id = 7;                                  // 模拟保存后数据库分配了 id

		assertThat(set.contains(e)).isFalse();     // 找不到了
		assertThat(set.remove(e)).isFalse();       // 也删不掉
		assertThat(set).hasSize(1);                // 但它明明还在里面
	}
}

package krungthai.gm.rcm.adm.manage.service;

import org.junit.jupiter.api.Test;
import org.springframework.boot.SpringBootVersion;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class GmRcmAdmManageServiceApplicationTests {

	@Test
	void checkSpringBootVersion() {
		assertEquals("3.5.0", SpringBootVersion.getVersion());
	}

}

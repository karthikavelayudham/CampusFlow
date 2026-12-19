
package com.campusflow.campusflow;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

@SpringBootTest
@TestPropertySource(properties = {
		"spring.datasource.url=jdbc:h2:mem:campusflow_test",
		"spring.datasource.driver-class-name=org.h2.Driver",
		"spring.datasource.username=sa",
		"spring.datasource.password=",
		"spring.jpa.hibernate.ddl-auto=create-drop",
		"jwt.secret=CampusFlowTestSecretKeyForTestingOnly12345678901234567890",
		"ADMIN_PASSWORD=CampusFlowTestPassword123"
})
class CampusflowApplicationTests {

	@Test
	void contextLoads() {
	}

}

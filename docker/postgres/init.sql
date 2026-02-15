-- Initialize databases for each microservice

CREATE DATABASE identity_service;
CREATE DATABASE account_service;
CREATE DATABASE payment_service;
CREATE DATABASE risk_service;
CREATE DATABASE notification_service;
CREATE DATABASE statement_service;
CREATE DATABASE audit_service;

-- GRANT privileges
GRANT ALL PRIVILEGES ON DATABASE identity_service TO nimbusbank;
GRANT ALL PRIVILEGES ON DATABASE account_service TO nimbusbank;
GRANT ALL PRIVILEGES ON DATABASE payment_service TO nimbusbank;
GRANT ALL PRIVILEGES ON DATABASE risk_service TO nimbusbank;
GRANT ALL PRIVILEGES ON DATABASE notification_service TO nimbusbank;
GRANT ALL PRIVILEGES ON DATABASE statement_service TO nimbusbank;
GRANT ALL PRIVILEGES ON DATABASE audit_service TO nimbusbank;
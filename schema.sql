CREATE TABLE IF NOT EXISTS users (
  id INT AUTO_INCREMENT PRIMARY KEY,
  username VARCHAR(100) UNIQUE,
  password_hash VARCHAR(255),
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS document (
  id INT AUTO_INCREMENT PRIMARY KEY,
  title VARCHAR(255),
  original_text CLOB,
  simplified_text CLOB,
  summary_text CLOB,
  uploaded_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  processed_at TIMESTAMP NULL,
  avg_risk_score DOUBLE
);

CREATE TABLE IF NOT EXISTS clause_flag (
  id INT AUTO_INCREMENT PRIMARY KEY,
  document_id INT,
  clause_text CLOB,
  clause_type VARCHAR(100),
  start_index INT,
  end_index INT,
  severity_score DOUBLE,
  FOREIGN KEY (document_id) REFERENCES document(id) ON DELETE CASCADE
);

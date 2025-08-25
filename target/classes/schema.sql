CREATE TABLE IF NOT EXISTS contas (
  id SERIAL PRIMARY KEY,
  numero_conta VARCHAR(32) NOT NULL UNIQUE,
  nome_titular VARCHAR(120) NOT NULL,
  saldo NUMERIC(19,2) NOT NULL CHECK (saldo >= 0)
);

CREATE TABLE IF NOT EXISTS transferencias (
  id SERIAL PRIMARY KEY,
  conta_origem_id BIGINT NOT NULL REFERENCES contas(id),
  conta_destino_id BIGINT NOT NULL REFERENCES contas(id),
  valor NUMERIC(19,2) NOT NULL CHECK (valor > 0),
  data_hora TIMESTAMP NOT NULL
);

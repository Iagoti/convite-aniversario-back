CREATE TABLE evento (
    id BIGSERIAL PRIMARY KEY,
    nome_aniversariante VARCHAR(100) NOT NULL,
    idade VARCHAR(50) NOT NULL,
    data_evento VARCHAR(100) NOT NULL,
    horario VARCHAR(50) NOT NULL,
    mensagem TEXT NOT NULL,
    local_festa VARCHAR(255) NOT NULL,
    endereco TEXT NOT NULL,
    link_maps TEXT,
    video_url TEXT NOT NULL,
    criado_em TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    atualizado_em TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE sugestao_presente (
    id BIGSERIAL PRIMARY KEY,
    evento_id BIGINT NOT NULL REFERENCES evento(id) ON DELETE CASCADE,
    titulo VARCHAR(100) NOT NULL,
    descricao VARCHAR(255) NOT NULL,
    icone VARCHAR(50) NOT NULL
);

CREATE TABLE confirmacao_presenca (
    id BIGSERIAL PRIMARY KEY,
    evento_id BIGINT NOT NULL REFERENCES evento(id),
    nome VARCHAR(150) NOT NULL,
    telefone VARCHAR(20) NOT NULL,
    quantidade_pessoas INTEGER NOT NULL CHECK (quantidade_pessoas BETWEEN 1 AND 20),
    observacao VARCHAR(500),
    status VARCHAR(30) NOT NULL CHECK (status IN ('CONFIRMADO', 'CANCELADO')),
    criado_em TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE admin_usuario (
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    senha VARCHAR(255) NOT NULL,
    criado_em TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_confirmacao_evento_status ON confirmacao_presenca(evento_id, status);

INSERT INTO evento (nome_aniversariante, idade, data_evento, horario, mensagem, local_festa, endereco, link_maps, video_url)
VALUES ('Isabella', '1 aninho', '18 de Julho', '16:00 horas',
        'Espero você para comemorar comigo esse dia tão especial!',
        'Salão de Festas Encanto', 'Rua das Flores, 123 - Centro',
        'https://maps.google.com', 'assets/videos/convite-isabella.mp4');

INSERT INTO sugestao_presente (evento_id, titulo, descricao, icone) VALUES
    (1, 'Roupas', 'Tamanho 2 anos', '👗'),
    (1, 'Sapatos', 'Tamanho 21/22', '👟'),
    (1, 'Brinquedos', 'Boneca, educativos', '🧸');

-- senha: 123456 (BCrypt)
INSERT INTO admin_usuario (nome, email, senha)
VALUES ('Administrador', 'admin@isabella.com', '$2a$10$SyOkKUVcaMKgbjf.7sWM5ONJCYhSjIgSzYa/vBw0Y5sq2c.UwRUvO');

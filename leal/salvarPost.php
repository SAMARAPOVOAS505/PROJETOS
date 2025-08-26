<?php
// Pega os dados enviados
$titulo = $_POST['titulo'];
$categoria = $_POST['categoria'];
$data = $_POST['data'];
$conteudo = $_POST['conteudo'];

// Cria um array com os dados
$post = [
    'titulo' => $titulo,
    'categoria' => $categoria,
    'data' => $data,
    'conteudo' => $conteudo
];

// Caminho para o arquivo JSON
$arquivo = 'posts.json';

// Lê o conteúdo atual
$posts = file_exists($arquivo) ? json_decode(file_get_contents($arquivo), true) : [];

// Adiciona o novo post no início do array
array_unshift($posts, $post);

// Salva novamente o arquivo
file_put_contents($arquivo, json_encode($posts, JSON_PRETTY_PRINT | JSON_UNESCAPED_UNICODE));

// Redireciona de volta com mensagem de sucesso
header("Location: form-autor.php?sucesso=1");
exit;

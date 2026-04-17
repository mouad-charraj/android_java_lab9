<?php
if ($_SERVER["REQUEST_METHOD"] == "POST") {
    include_once '../classes/Etudiant.php';
    include_once '../service/EtudiantService.php';

    $id = null;

    if (isset($_SERVER["CONTENT_TYPE"]) && strpos($_SERVER["CONTENT_TYPE"], "application/json") !== false) {
        $postData = json_decode(file_get_contents("php://input"), true);
        if ($postData) {
            $id = isset($postData['id']) ? $postData['id'] : null;
        }
    } else {
        $id = isset($_POST['id']) ? $_POST['id'] : null;
    }

    if ($id) {
        $es = new EtudiantService();
        $es->delete(new Etudiant($id, "", "", "", ""));
    }

    header('Content-Type: application/json');
    echo json_encode(isset($es) ? $es->findAll() : []);
}
?>

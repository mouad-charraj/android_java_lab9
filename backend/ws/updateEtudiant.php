<?php
if ($_SERVER["REQUEST_METHOD"] == "POST") {
    include_once '../classes/Etudiant.php';
    include_once '../service/EtudiantService.php';

    $id = null;
    $nom = null;
    $prenom = null;
    $ville = null;
    $sexe = null;

    if (isset($_SERVER["CONTENT_TYPE"]) && strpos($_SERVER["CONTENT_TYPE"], "application/json") !== false) {
        $postData = json_decode(file_get_contents("php://input"), true);
        if ($postData) {
            $id = isset($postData['id']) ? $postData['id'] : null;
            $nom = isset($postData['nom']) ? $postData['nom'] : null;
            $prenom = isset($postData['prenom']) ? $postData['prenom'] : null;
            $ville = isset($postData['ville']) ? $postData['ville'] : null;
            $sexe = isset($postData['sexe']) ? $postData['sexe'] : null;
        }
    } else {
        $id = isset($_POST['id']) ? $_POST['id'] : null;
        $nom = isset($_POST['nom']) ? $_POST['nom'] : null;
        $prenom = isset($_POST['prenom']) ? $_POST['prenom'] : null;
        $ville = isset($_POST['ville']) ? $_POST['ville'] : null;
        $sexe = isset($_POST['sexe']) ? $_POST['sexe'] : null;
    }

    if ($id) {
        $es = new EtudiantService();
        $es->update(new Etudiant($id, $nom, $prenom, $ville, $sexe));
    }

    header('Content-Type: application/json');
    echo json_encode(isset($es) ? $es->findAll() : []);
}
?>

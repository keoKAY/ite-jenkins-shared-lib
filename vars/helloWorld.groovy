import utils.docker.Constants; 

def call(){
    sh """

    echo "TELEGRAM IS : ${Constants.TELEGRAM_MESSAGE}"
    echo "EMAIL IS: ${Constants.EMAIL_MESSAGE}" 
    whoami
    curl ifconfig.me 
    docker --version 
    echo "Hello from  Shared Libraries " 
    """
}


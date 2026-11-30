def call(){
    sh """
    whoami
    curl ifconfig.me 
    docker --version 
    echo "Hello from  Shared Libraries " 
    """
}


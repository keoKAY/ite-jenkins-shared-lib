def call(Map config =[:]){

    def imageName = config.imageName
    def imageTag = config.imageTag ?: "1.0.${env.BUILD_NUMBER}"
    def dockerfile= config.dockerfile ?: "Dockerfile"
    def template = config.template // spring.Dockerfile, react.Dockerfile

    if(!imageName){
        error "Image name is required! "
    }
    if(!fileExists(dockerfile) && template){
        // generate a dockerfile 
        def content = libraryResource("docker/${template}")
        // create file based dockerfile variable 
        writeFile(
            file: dockerfile , 
            text: content 
        )
    }
    def fullImage = "${imageName}:${imageTag}"
    sh """
        docker build -t ${fullImage} -f ${dockerfile} .
    """
    echo "Docker Build Success! Image name = ${fullImage}"

    return fullImage
}
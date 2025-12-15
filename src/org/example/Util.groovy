package org.example
class Util implements Serializable{
	static void printBuildInfo(script){
		script.echo "Build #${script.env.BUILD_NUMBER} for ${script.env.JOB_NAME} !"
}
}

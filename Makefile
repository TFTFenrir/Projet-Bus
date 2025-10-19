dest = classes 
srcp = -sourcepath src 

classpath : 
	export CLASSPATH="src:classes:test:junit-console.jar"

all : 
	javac $(srcp) src/*.java -d $(dest)

accessory :
	javac $(srcp) src/vehicle/accessory/*.java -d $(dest)

vehicle :
	javac $(srcp) src/vehicle/*.java -d $(dest)

test :
	javac -classpath junit-console.jar:classes tests/vehicle/*.java 
	javac -classpath junit-console.jar:classes tests/vehicle/accessory/*.java
	java -jar junit-console.jar -classpath tests:classes -scan-classpath 
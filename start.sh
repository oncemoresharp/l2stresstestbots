#!/bin/bash

while :;
do
	mv stdout.log "log/`date +%Y-%m-%d_%H-%M-%S`_stdout.log"
	nice -n -2 java -server -Xmx5G -Xms5G -Dfile.encoding=UTF-8 -classpath "l2walker.jar:libs/commons-lang3-3.7.jar:libs/sqlite-jdbc-3.7.2.jar:libs/javolution-5.5.1.jar:libs/jawnae-pyronet-bin-140.jar:libs/mmocore.jar:libs/jacksum.jar:libs/db4o-6.4.14.8131-java5.jar" fw.game.StressTestBot QBOT 500 500 94.130.15.125 2 447 false false > stdout.log 2>&1
	[ $? -ne 2 ] && break
	sleep 10;
done

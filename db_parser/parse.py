
import sqlite3
import re

con = sqlite3.connect('db.sqlite')
cur = con.cursor()

skillname = {}

with open('Skillgrp.txt', 'r', encoding='utf8') as grp:
    for line in grp.readlines():
        data = line.strip().split('\t')
        if data[0] == 'skill_macro_begin':
            skill_id = int(data[1].split('=')[1])
            auto_use_type = data[2].split('=')[1]
            skillname[skill_id] = [auto_use_type]
    with open('skillname.txt', 'r', encoding='utf8') as name:
        for line in name.readlines():
            data = line = line.strip().split('\t')
            skill_id = int(data[1].split('=')[1])
            skill_level = data[2].split('=')[1]
            skill_name = data[4].split('=')[1][1:-1]
            if skill_id not in skillname:
                skillname[skill_id] = [0]
            if len(skillname[skill_id]) != 1:
                continue
            skillname[skill_id].append(skill_name)
            # skillname[skill_id].append(skill_level)


cur.execute('DELETE FROM skills')

for id in skillname.keys():
    auto_use_type = int(skillname[id][0])
    if auto_use_type > 0:
        skill_name = skillname[id][1]
        cur.execute('INSERT INTO skills (skill_id, name, icon, auto_use_type) VALUES (?, ?, ?, ?)', (id, skill_name, 'skill0000', auto_use_type))
        # cur.connection.commit()
        # print(skillname[id])

con.commit()
con.close()
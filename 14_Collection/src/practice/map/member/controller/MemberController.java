package practice.map.member.controller;

import practice.map.member.model.vo.Member;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeMap;

public class MemberController {

    private HashMap<String, Member> map = new HashMap<String, Member>();

    public boolean joinMembership(String id, Member m) {
        if (!map.containsKey(id)) {
            map.put(id, m);
            return true;
        } else {
            return false;
        }
    }

    public String logIn(String id, String password) {
        if (map.containsKey(id)) {
            Member m = map.get(id);
            String savedPw = m.getPassword();

            if (savedPw.equals(password))
                return m.getName();
            else
                return null;
        }
        return null;
    }

    public boolean changePassword(String id, String oldPw, String newPw) {
        boolean existedId = map.containsKey(id);

        Member m = map.get(id);
        String savedPw = m.getPassword();
        boolean existedPw = savedPw.equals(oldPw);

        if (existedId && existedPw) {
            m.setPassword(newPw);
            return true;
        }

        return false;
    }

    public void changeName(String id, String newName) {
        Member m = map.get(id);
        m.setName(newName);
    }

    public TreeMap<String, String> sameName(String name) {
        TreeMap<String, String> same = new TreeMap<String, String>();
        Set<String> set = map.keySet();
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            String key = it.next();
            Member m = map.get(key);
            if (m.getName().equals(name)) {
                same.put(key, name);
            }
        }

        return same;
    }
}
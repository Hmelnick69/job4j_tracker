package ru.job4j.hashmap;

import java.util.*;

public class AnalyzeByMap {
    public static double averageScore(List<Pupil> pupils) {
        double sumScore = 0;
        double index = 0;
        for (Pupil pupil : pupils) {
            for (Subject subject : pupil.subjects()) {
                sumScore += subject.score();
                index++;
            }
        }
        return sumScore / index;
    }

    public static List<Label> averageScoreByPupil(List<Pupil> pupils) {
        List<Label> averageScore = new ArrayList<>();
        for (Pupil pupil : pupils) {
            double sumByPupil = 0;
            double index = 0;
            for (Subject subject : pupil.subjects()) {
                sumByPupil += subject.score();
                index++;
            }
            double result = sumByPupil / index;
            Label averageScoreByPupil = new Label(pupil.name(), result);
            averageScore.add(averageScoreByPupil);
        }
        return averageScore;
    }

    public static List<Label> averageScoreBySubject(List<Pupil> pupils) {
        List<Label> averageSubject = new ArrayList<>();
        Map<String, List<Integer>> scoreSubjects = new HashMap<>();
        for (Pupil pupil : pupils) {
            for (Subject subject : pupil.subjects()) {
                String name = subject.name();
                scoreSubjects.putIfAbsent(name, new ArrayList<>());
                var scores = scoreSubjects.get(name);
                scores.add(subject.score());
            }
        }
        for (Map.Entry<String, List<Integer>> scoreSubject : scoreSubjects.entrySet()) {
            double scoreSum = 0;
            for (int score : scoreSubject.getValue()) {
                scoreSum += score;
            }
            double result = scoreSum / scoreSubject.getValue().size();
            Label label = new Label(scoreSubject.getKey(), result);
            averageSubject.add(label);
        }
        return averageSubject;
    }

    public static Label bestStudent(List<Pupil> pupils) {
        List<Label> bestStudents = new ArrayList<>();
        for (Pupil pupil : pupils) {
            double sumByPupil = 0;
            for (Subject subject : pupil.subjects()) {
                sumByPupil += subject.score();
            }
            Label student = new Label(pupil.name(), sumByPupil);
            bestStudents.add(student);
        }
        bestStudents.sort(Label::compareTo);
        Label best = bestStudents.get(bestStudents.size() - 1);
        return best;
    }

    public static Label bestSubject(List<Pupil> pupils) {
        List<Label> labels = new ArrayList<>();
        Map<String, List<Integer>> subjects = new HashMap<>();
        for (Pupil pupil : pupils) {
            for (Subject subject : pupil.subjects()) {
                String name = subject.name();
                subjects.putIfAbsent(name, new ArrayList<>());
                var scores = subjects.get(name);
                scores.add(subject.score());
            }
        }
        for (Map.Entry<String, List<Integer>> subject : subjects.entrySet()) {
            var name = subject.getKey();
            List<Integer> scores = subject.getValue();
            var scoreSum = 0;
            for (int score : scores) {
                scoreSum += score;
            }
            Label label = new Label(name, scoreSum);
            labels.add(label);
        }
        labels.sort(Label::compareTo);
        Label best = labels.get(labels.size() - 1);
        return best;
    }
}
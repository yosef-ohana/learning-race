package com.example.learningrace.persist;

import com.example.learningrace.entity.QuestionTemplateEntity;
import com.example.learningrace.entity.RaceEntity;
import com.example.learningrace.entity.RaceParticipantEntity;
import com.example.learningrace.entity.RaceQuestionEntity;
import com.example.learningrace.entity.UserEntity;
import com.example.learningrace.enums.RaceStatus;
import com.example.learningrace.enums.UserRole;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
@Transactional
public class Persist {

    private final SessionFactory sessionFactory;

    public Persist(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    private Session currentSession() {
        return sessionFactory.getCurrentSession();
    }

    // =========================
    // auth
    // =========================

    public UserEntity findTeacherByLogin(String loginName) {
        String hql = """
                from UserEntity u
                where u.loginName = :loginName
                  and u.role = :role
                  and u.active = true
                """;

        List<UserEntity> results = currentSession()
                .createQuery(hql, UserEntity.class)
                .setParameter("loginName", loginName)
                .setParameter("role", UserRole.TEACHER)
                .setMaxResults(1)
                .getResultList();

        return results.isEmpty() ? null : results.get(0);
    }

    public UserEntity saveUser(UserEntity user) {
        currentSession().persist(user);
        return user;
    }


    public void updateUserToken(Long userId, String token) {
        UserEntity user = currentSession().get(UserEntity.class, userId);
        if (user != null) {
            user.setToken(token);
            currentSession().merge(user);
        }
    }

    public UserEntity findUserByToken(String token) {
        String hql = """
        from UserEntity u
        where u.token = :token
          and u.active = true
        """;

        return currentSession().createQuery(hql, UserEntity.class)
                .setParameter("token", token)
                .uniqueResult();
    }

    // =========================
    // race
    // =========================

    public RaceEntity createRace(RaceEntity race) {
        currentSession().persist(race);
        return race;
    }

    public RaceEntity findRaceById(Long raceId) {
        return currentSession().get(RaceEntity.class, raceId);
    }

    public RaceEntity findRaceByRoomCode(String roomCode) {
        String hql = """
                from RaceEntity r
                where r.roomCode = :roomCode
                """;

        List<RaceEntity> results = currentSession()
                .createQuery(hql, RaceEntity.class)
                .setParameter("roomCode", roomCode)
                .setMaxResults(1)
                .getResultList();

        return results.isEmpty() ? null : results.get(0);
    }

    public void updateRaceStatus(Long raceId, String status) {
        RaceEntity race = currentSession().get(RaceEntity.class, raceId);
        if (race != null && status != null && !status.isBlank()) {
            race.setStatus(RaceStatus.valueOf(status));
            currentSession().merge(race);
        }
    }

    // =========================
    // participation
    // =========================

    public long countParticipantsByRaceId(Long raceId) {
        String hql = """
                select count(rp.id)
                from RaceParticipantEntity rp
                where rp.raceId = :raceId
                """;

        Long count = currentSession()
                .createQuery(hql, Long.class)
                .setParameter("raceId", raceId)
                .uniqueResult();

        return count == null ? 0L : count;
    }

    public List<RaceParticipantEntity> findParticipantsByRaceId(Long raceId) {
        String hql = """
                from RaceParticipantEntity rp
                where rp.raceId = :raceId
                order by rp.joinOrder asc
                """;

        return currentSession()
                .createQuery(hql, RaceParticipantEntity.class)
                .setParameter("raceId", raceId)
                .getResultList();
    }

    public UserEntity createStudentUser(UserEntity user) {
        currentSession().persist(user);
        return user;
    }

    public RaceParticipantEntity joinRace(RaceParticipantEntity participant) {
        currentSession().persist(participant);
        return participant;
    }

    public RaceParticipantEntity findParticipantByRaceAndUser(Long raceId, Long userId) {
        String hql = """
                from RaceParticipantEntity rp
                where rp.raceId = :raceId
                  and rp.userId = :userId
                """;

        List<RaceParticipantEntity> results = currentSession()
                .createQuery(hql, RaceParticipantEntity.class)
                .setParameter("raceId", raceId)
                .setParameter("userId", userId)
                .setMaxResults(1)
                .getResultList();

        return results.isEmpty() ? null : results.get(0);
    }

    public RaceParticipantEntity findParticipantByTokenAndRace(String token, Long raceId) {
        String hql = """
                from RaceParticipantEntity rp
                where rp.raceId = :raceId
                  and rp.userId = (
                      select u.id
                      from UserEntity u
                      where u.token = :token
                        and u.active = true
                  )
                """;

        List<RaceParticipantEntity> results = currentSession()
                .createQuery(hql, RaceParticipantEntity.class)
                .setParameter("raceId", raceId)
                .setParameter("token", token)
                .setMaxResults(1)
                .getResultList();

        return results.isEmpty() ? null : results.get(0);
    }

    // =========================
    // question
    // =========================

    public QuestionTemplateEntity findActiveMathTemplate() {
        String hql = """
                from QuestionTemplateEntity qt
                where qt.isActive = true
                order by qt.id asc
                """;

        List<QuestionTemplateEntity> results = currentSession()
                .createQuery(hql, QuestionTemplateEntity.class)
                .setMaxResults(1)
                .getResultList();

        return results.isEmpty() ? null : results.get(0);
    }

    public RaceQuestionEntity createRaceQuestion(RaceQuestionEntity raceQuestion) {
        currentSession().persist(raceQuestion);
        return raceQuestion;
    }

    public RaceQuestionEntity findOpenQuestionForParticipant(Long participantId) {
        String hql = """
                from RaceQuestionEntity rq
                where rq.participantId = :participantId
                  and rq.isAnswered = false
                order by rq.issuedAt desc
                """;

        List<RaceQuestionEntity> results = currentSession()
                .createQuery(hql, RaceQuestionEntity.class)
                .setParameter("participantId", participantId)
                .setMaxResults(1)
                .getResultList();

        return results.isEmpty() ? null : results.get(0);
    }

    public void markQuestionAnswered(Long questionId, boolean wasCorrect) {
        RaceQuestionEntity question = currentSession().get(RaceQuestionEntity.class, questionId);
        if (question != null) {
            question.setIsAnswered(true);
            question.setWasCorrect(wasCorrect);
            question.setAnsweredAt(LocalDateTime.now());
            currentSession().merge(question);
        }
    }

    // =========================
    // gameplay
    // =========================

    public void updateParticipantProgress(Long participantId, int pointsDelta, int progressDelta) {
        RaceParticipantEntity participant = currentSession().get(RaceParticipantEntity.class, participantId);
        if (participant != null) {
            participant.setPoints(participant.getPoints() + pointsDelta);
            participant.setPosition(participant.getPosition() + progressDelta);
            participant.setLastActionAt(LocalDateTime.now());
            currentSession().merge(participant);
        }
    }

    // =========================
    // dashboard
    // =========================

    public Object buildSnapshotData(Long raceId) {
        RaceEntity race = findRaceById(raceId);
        List<RaceParticipantEntity> participants = findParticipantsByRaceId(raceId);

        List<Map<String, Object>> participantsPositions = new ArrayList<>();
        List<Map<String, Object>> leaderboard = new ArrayList<>();
        List<Map<String, Object>> recentEvents = new ArrayList<>();

        List<RaceParticipantEntity> byPosition = new ArrayList<>(participants);
        byPosition.sort(Comparator.comparingInt(RaceParticipantEntity::getPosition).reversed());

        for (RaceParticipantEntity participant : byPosition) {
            Map<String, Object> row = new HashMap<>();
            row.put("participantId", participant.getId());
            row.put("userId", participant.getUserId());
            row.put("position", participant.getPosition());
            row.put("points", participant.getPoints());
            participantsPositions.add(row);
        }

        List<RaceParticipantEntity> byPoints = new ArrayList<>(participants);
        byPoints.sort(Comparator.comparingInt(RaceParticipantEntity::getPoints).reversed());

        for (RaceParticipantEntity participant : byPoints) {
            Map<String, Object> row = new HashMap<>();
            row.put("participantId", participant.getId());
            row.put("userId", participant.getUserId());
            row.put("points", participant.getPoints());
            row.put("position", participant.getPosition());
            leaderboard.add(row);
        }

        Map<String, Object> snapshot = new HashMap<>();
        snapshot.put("raceStatus", race == null ? null : race.getStatus());
        snapshot.put("participantsPositions", participantsPositions);
        snapshot.put("leaderboard", leaderboard);
        snapshot.put("recentEvents", recentEvents);

        return snapshot;
    }
}
package com.example.rewardscratchcardmanagementsystem.repository;


import com.example.rewardscratchcardmanagementsystem.dto.CardValueCount;
import com.example.rewardscratchcardmanagementsystem.dto.ProviderCardCount;
import com.example.rewardscratchcardmanagementsystem.entity.CardStatus;
import com.example.rewardscratchcardmanagementsystem.entity.PhoneCard;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Repository
public interface PhoneCardRepository extends JpaRepository<PhoneCard, Long> {

    //xử lí ngày lập tức khi claim thưởng từ user
    //1 lần quay chỉ claim 1 card cho 1 user
    @Query(value = "SELECT p from PhoneCard where p.status = :status order by p.createAt ASC limit 1", nativeQuery = true)
    Optional<PhoneCard> findFirstAvailableCard(@Param("status")CardStatus status);

    //trường hợp ưu tiên user chọn provider card
    @Query(value = "SELECT * FROM PhoneCard WHERE status = :status AND provider = :provider ORDER BY create_at ASC LIMIT 1", nativeQuery = true)
    Optional<PhoneCard> findFirstByStatusAndProviderOrderByCreateAtAsc(
            @Param("status") String status,
            @Param("provider") String provider
    );

    //PhoneCard findFirstByStatusAndProviderOrderByCreateAtAsc(CardStatus status, String provider);

//    // Đếm số lượng theo status
//    @Query("SELECT COUNT(p) FROM PhoneCard p WHERE p.status = :status")
//    Long countByStatus(@Param("status") CardStatus status);
//
//    // Đếm số lượng theo status và provider
//    @Query("SELECT COUNT(p) FROM PhoneCard p WHERE p.status = :status AND p.provider = :provider")
//    Long countByStatusAndProvider(@Param("status") CardStatus status, @Param("provider") String provider);

    Long countByStatus(CardStatus status);
    Long countByStatusAndProvider(CardStatus status, String provider);


    //Find card theo status >> Paging
    Page<PhoneCard> findByStatus(CardStatus cardStatus, Pageable pageable);

    //Find card theo provider >> Paging
    Page<PhoneCard>findCardByProvider(String provider, Pageable pageable);

    //Find card theo status & provider >> Paging
    Page<PhoneCard> findCardByStatusAndProvider(CardStatus cardStatus, String provider, Pageable pageable);


    //check card exist by Card Code
    boolean existsByCardCode(String cardCode);

    //findAll Cards existed trong list
    @Query("SELECT p FROM PhoneCard p WHERE p.cardCode IN :cardCodes")
//    List<PhoneCard> findAllByCardCodeIn(@Param("cardCodes") Collection<String> cardCodes);
    Set<String>findAllByCardCodeIn(@Param("cardCodes") Collection<String> cardCodes);

    //List cards theo provider
    @Query("SELECT new com.example.rewardscratchcardmanagementsystem.dto.ProviderCardCount(p.provider, COUNT(p)) FROM PhoneCard p WHERE p.status = :status GROUP BY p.provider")
    List<ProviderCardCount> getCardCountByProvider(@Param("status") CardStatus status);

    //List cards theo value card
    @Query("select new com.example.rewardscratchcardmanagementsystem.dto.CardValueCount(p.cardValue, count(p)) from PhoneCard p where p.status = :status group by p.cardValue order by p.cardValue ")
    List<CardValueCount> getCardCountByValue(@Param("status") CardStatus cardStatus);









}

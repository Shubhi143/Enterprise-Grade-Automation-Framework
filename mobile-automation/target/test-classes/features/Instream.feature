@adtech @inStreamVideoAds
Feature: inStreamVideo Ads

  @Sanity
  Scenario Outline: IA_TC_001 - verify that Instream Video Ad is displayed.
    Given  enter mobile number
    And    select any <Environment> Environment from dropdown and apply
    Then   select any <ClientID> Client from dropdown and apply
    Then   click on continue button
    Then   click on inStreamVideoAds button
    Then   enter the slot name
    Then   click on play stream button
    Then   verify that Instream Video Ad is displayed Successfully
    Then   verify that Instream Video Ad Impression event is recorded
   # Then   click on play/pause  button
    Then   click on SKIP AD button
    Then   verify that Instream video ad is clickable
    Then   verify that Instream Video Ad Click event is recorded
    Then   verify redirection title for Instream Video Ad
    #Then   verify the outstream video ad refresh functionality

    Examples:
      | Environment | ClientID   |
      | PREPROD     | Wynk Music |




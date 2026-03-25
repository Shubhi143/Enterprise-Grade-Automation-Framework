@adtech @outStreamVideoAds
Feature: outStreamVideo Ads

  @Sanity
  Scenario Outline: OA_TC_001 - verify that Outstream Video Ad is displayed
    Given  enter mobile number
    And    select any <Environment> Environment from dropdown and apply
    Then   select any <ClientID> Client from dropdown and apply
    Then   click on continue button
    Then   click on outStreamVideoAds button
    Then   enter the valid slot name
    Then   click play outstream ad button
    Then   verify that outstream Video Ad is displayed successfully
    Then   verify that outstreamVideo Ad Impression event is recorded
    Then   click on TogglePlayback button
    Then   click on AdSkip button
    Then   verify that Outstream video ad is clickable
    Then   verify that outstreamVideo Ad Click event is recorded
    Then   verify redirection title for Video Ad
    #Then   verify the outstream video ad refresh functionality

    Examples:
      | Environment | ClientID     |
      | PREPROD     | Wynk Music   |

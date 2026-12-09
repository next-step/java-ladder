# 구현할 기능 목록

## Name
- [x] 이름을 생성한다. 앞뒤 공백은 제거한다
- [x] 이름이 null·빈 값·공백이면 예외가 발생한다
- [x] 이름이 5글자를 초과하면 예외가 발생한다
- [x] 출력 폭 계산을 위해 이름의 길이를 제공한다

## Participants
- [x] Name 목록으로 참여자들을 생성한다 (일급 컬렉션)
- [x] 쉼표(,)로 구분된 입력 문자열을 Name 목록으로 변환해 생성한다 (부생성자)
- [x] 참여자가 2명 미만이면 예외가 발생한다
- [x] 참여자 수를 제공한다

## Height
- [x] 사다리 높이를 생성한다
- [x] 높이가 1 미만이면 예외가 발생한다

## LineGenerator
- [x] 가로 라인 배치 여부를 결정하는 인터페이스를 정의한다
- [x] 무작위로 결정하는 RandomLineGenerator를 구현한다

## Line
- [x] LineGenerator와 협력해 참여자 수에 맞는 지점(참여자 수 - 1개)을 가진 한 층을 생성한다
- [x] 직전 지점에 가로 라인이 있으면 현재 지점에는 라인을 놓지 않는다 (겹침 금지)
- [x] 가로 라인이 연속으로 겹치면 예외가 발생한다
- [x] 출력을 위해 각 지점의 라인 유무를 제공한다

## Ladder
- [x] Height·참여자 수·LineGenerator를 받아 높이만큼의 Line을 생성한다 (일급 컬렉션)
- [x] 출력을 위해 Line 목록을 제공한다

## Prize
- [x] 실행 결과를 생성한다. 앞뒤 공백은 제거한다
- [x] 실행 결과가 null·빈 값·공백이면 예외가 발생한다
- [x] 출력을 위해 결과 값을 제공한다

## Prizes
- [x] Prize 목록으로 실행 결과들을 생성한다 (일급 컬렉션)
- [x] 쉼표(,)로 구분된 입력 문자열을 Prize 목록으로 변환해 생성한다 (부생성자)
- [x] 위치의 실행 결과를 제공한다 (prizeAt)
- [x] 결과 개수를 제공한다 (LadderGame의 개수 일치 검증에 사용)

## Line — move 행위 추가 (기존 객체)
- [x] 왼쪽 지점에 가로 라인이 있으면 왼쪽으로 이동한 위치를 반환한다
- [x] 오른쪽 지점에 가로 라인이 있으면 오른쪽으로 이동한 위치를 반환한다
- [x] 양쪽에 가로 라인이 없으면 제자리 위치를 반환한다

## Ladder — climb 행위 추가 (기존 객체)
- [x] 시작 위치에서 모든 Line의 이동을 차례로 적용해 도착 위치를 반환한다

## Participants — nameAt 행위 추가 (기존 객체)
- [x] 위치의 참여자 이름을 제공한다

## GameResult
- [x] Name→Prize 매핑으로 게임 결과를 생성한다 (일급 컬렉션)
- [x] 이름으로 개인별 결과를 조회한다 (prizeOf)
- [x] 없는 이름으로 조회하면 예외가 발생한다
- [x] 전체 참여자의 (이름, 결과) 목록을 제공한다 (all)

## LadderGame
- [x] Participants·Ladder·Prizes를 받아 게임을 생성한다. 이때 결과 개수와 참여자 수 일치를 보장한다
- [x] play()가 모든 참여자를 사다리에 태워 GameResult를 반환한다
- [x] play()는 몇 번 호출해도 같은 결과를 반환한다

## EndPositions (매핑 검증을 사다리 내부 로직과 분리하는 리팩터링)
- [x] 도착 위치 목록으로 생성한다 (일급 값, 0~n-1 순열 검증)
- [x] 위치가 중복되거나 범위를 벗어나면 예외가 발생한다
- [x] 시작 위치의 도착 위치를 제공한다 (positionAt)

## Ladder — endPositions 행위 추가 (기존 객체)
- [x] 모든 시작 위치의 도착 위치를 EndPositions로 반환한다

## GameResult — EndPositions 부생성자 추가 (기존 객체)
- [x] Participants·EndPositions·Prizes로 게임 결과를 생성한다 (사다리 없이 매핑 검증 가능)

## LadderGame — play 단순화 (리팩터링)
- [x] play가 endPositions와 GameResult 부생성자에 위임한다. 매핑 단위 테스트는 하위로 이동

## Position (위치 원시값 포장 리팩터링)
- [x] 위치를 생성한다. 음수면 예외가 발생한다
- [x] 왼쪽/오른쪽으로 한 칸 이동한 위치를 반환한다 (left/right)
- [x] 위치를 쓰는 시그니처(Line.move, Ladder.climb, EndPositions, Participants.nameAt, Prizes.prizeAt)를 Position으로 전환한다

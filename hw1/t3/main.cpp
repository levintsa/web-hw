#include <iostream>
#include <string>

using namespace std;

int main()
{
    //"&proof=2116&amount=46&submit=Submit"
    string start = R"(curl "http://1d3p.wp.codeforces.com/new" -X POST -H "User-Agent: Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:130.0) Gecko/20100101 Firefox/130.0" -H "Accept: text/html,application/xhtml+xml,application/xml;q=0.9,image/avif,image/webp,image/png,image/svg+xml,*/*;q=0.8" -H "Accept-Language: ru-RU,ru;q=0.8,en-US;q=0.5,en;q=0.3" -H "Accept-Encoding: gzip, deflate" -H "Content-Type: application/x-www-form-urlencoded" -H "Origin: http://1d3p.wp.codeforces.com" -H "Connection: keep-alive" -H "Referer: http://1d3p.wp.codeforces.com/" -H "Cookie: _ga_K230KVN22K=GS1.1.1727035268.1.1.1727035328.0.0.0; _ga=GA1.2.1128519083.1727035268; _gid=GA1.2.138383843.1727035269; JSESSIONID=3A9890253EE0387BB195B5948A25D9D2" -H "Upgrade-Insecure-Requests: 1" -H "Priority: u=0, i" --data-raw "_af=34be50b38beccce4)";
    string proof = "&proof=";
    string amount = "&amount=";
    string submit = R"(&submit=Submit")";
    for (int i = 1; i <= 100; ++i) {
        string s = start + proof + to_string(i * i) + amount + to_string(i) + submit;
        cout << s << endl;
    }
    return 0;
}

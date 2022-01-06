#include <bits/stdc++.h>

using namespace std;

map<char, int> get_freq_map(string input)
{
    map<char, int> element_quantity;

    unsigned int i = 0;
    while (i < input.length())
    {
        if (isalpha(input[i]))
        {
            char element = input[i];
            ++i;
            if (i < input.length() && isdigit(input[i]))
            {
                int num_end = i;
                while (isdigit(input[num_end]))
                {
                    ++num_end;
                }
                int quant = stoi(input.substr(i, num_end - i));
                element_quantity[element] += quant;
                i = num_end;
            }
            else
            {
                ++element_quantity[element];
            }
        }
    }

    return element_quantity;
}

int main()
{
    string input, output;
    int input_quantity;

    cin >> input >> input_quantity >> output;

    auto input_map = get_freq_map(input);
    auto output_map = get_freq_map(output);

    auto ans = 0x3f3f3f3f;
    for (const auto &pair : output_map)
    {
        ans = min(ans, input_map[pair.first] * input_quantity / pair.second);
    }

    cout << (ans == 0x3f3f3f3f ? 0 : ans);
}
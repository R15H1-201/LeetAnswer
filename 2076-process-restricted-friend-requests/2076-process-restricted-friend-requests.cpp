class Solution {
public:
    vector<bool> friendRequests(int n, vector<vector<int>>& restrictions, vector<vector<int>>& requests) {
        vector<int> parent(n);
        iota(parent.begin(), parent.end(), 0);
        function<int(int)> find = [&](int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        };
        vector<bool> result;
        for (auto& request : requests) {
            int person1 = request[0];
            int person2 = request[1];
            int root1 = find(person1);
            int root2 = find(person2);          
            if (root1 == root2) {
                result.push_back(true);
            } else {
                bool canMerge = true;
                for (auto& restriction : restrictions) {
                    int restrictedRoot1 = find(restriction[0]);
                    int restrictedRoot2 = find(restriction[1]);
                    if ((root1 == restrictedRoot1 && root2 == restrictedRoot2) || 
                        (root1 == restrictedRoot2 && root2 == restrictedRoot1)) {
                        canMerge = false;
                        break;
                    }
                }
                result.push_back(canMerge);              
                if (canMerge) {
                    parent[root1] = root2;  
                }
            }
        }
        return result;
    }
};
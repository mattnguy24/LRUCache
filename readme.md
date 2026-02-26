Simple LRU Cache implemented using double linked list and hashmap.

Example usage found in main
User can set capacity and use printall function to view current status of LRUCache

LRU Cache works by removing the last used item in cache.

Both GET and PUT calls will bump a item to the top of the cache.
Using a PUT when cache is at max capacity will remove last used item.

Get and Put work in O(1) time by tracking both the head and tail of the linked list.

Printing entire list works in O(n) time (traversing linked list).
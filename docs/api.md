# AI Code Review System API 文档

## 概述

| 模块 | 基础路径 | 说明 |
|------|---------|------|
| AI 模型 | `/api/ai-models` | AI 模型配置管理 |
| 仓库 | `/api/repositories` | Git 仓库管理 |
| Prompt 模板 | `/api/prompts` | Prompt 模板管理 |
| 依赖图 | `/api/repositories/{repositoryId}/prompt-graph` | 仓库 Prompt 依赖图管理 |

---

## 1. AI 模型管理

### 1.1 分页查询

```http
GET /api/ai-models
```

**Query 参数：**
| 参数 | 类型 | 必填 | 说明 |
|------|------|------|------|
| current | Long | 否 | 当前页码，默认 1 |
| size | Long | 否 | 每页大小，默认 10 |
| name | String | 否 | 模型名称（模糊匹配） |

**响应：** `PageDTO<AiModelVO>`

---

### 1.2 获取详情

```http
GET /api/ai-models/{id}
```

**路径参数：**
| 参数 | 类型 | 必填 | 说明 |
|------|------|------|------|
| id | Long | 是 | 模型ID |

**响应：** `AiModelVO`

---

### 1.3 新增

```http
POST /api/ai-models
```

**请求体：** `AiModelSaveDTO`
```json
{
  "name": "GPT-4",
  "provider": "openai",
  "modelName": "gpt-4",
  "apiKey": "sk-xxx",
  "baseUrl": "https://api.openai.com/v1",
  "maxTokens": 4096,
  "temperature": 0.7,
  "isDefault": false
}
```

**响应：** `Long` (新增的ID)

---

### 1.4 修改

```http
PUT /api/ai-models/{id}
```

**路径参数：**
| 参数 | 类型 | 必填 | 说明 |
|------|------|------|------|
| id | Long | 是 | 模型ID |

**请求体：** `AiModelUpdateDTO`

**响应：** `Boolean`

---

### 1.5 删除

```http
DELETE /api/ai-models/{id}
```

**路径参数：**
| 参数 | 类型 | 必填 | 说明 |
|------|------|------|------|
| id | Long | 是 | 模型ID |

**响应：** `Boolean`

---

### 1.6 获取默认配置

```http
GET /api/ai-models/default
```

**响应：** `AiModelVO`

---

## 2. 仓库管理

### 2.1 分页查询

```http
GET /api/repositories
```

**Query 参数：**
| 参数 | 类型 | 必填 | 说明 |
|------|------|------|------|
| current | Long | 否 | 当前页码 |
| size | Long | 否 | 每页大小 |
| name | String | 否 | 仓库名称（模糊匹配） |

**响应：** `PageDTO<RepositoryVO>`

---

### 2.2 获取详情

```http
GET /api/repositories/{id}
```

**响应：** `RepositoryVO`

---

### 2.3 新增

```http
POST /api/repositories
```

**请求体：** `RepositorySaveDTO`
```json
{
  "name": "my-project",
  "platform": "gitlab",
  "projectId": "12345",
  "accessToken": "glpat-xxx",
  "webhookSecret": "secret",
  "aiModelId": 1
}
```

**响应：** `Long`

---

### 2.4 修改

```http
PUT /api/repositories/{id}
```

**请求体：** `RepositoryUpdateDTO`

**响应：** `Boolean`

---

### 2.5 删除

```http
DELETE /api/repositories/{id}
```

**响应：** `Boolean`

---

### 2.6 启用/禁用

```http
PUT /api/repositories/{id}/toggle
```

**响应：** `Boolean`

---

## 3. Prompt 模板管理

### 3.1 分页查询

```http
GET /api/prompts
```

**Query 参数：**
| 参数 | 类型 | 必填 | 说明 |
|------|------|------|------|
| current | Long | 否 | 当前页码 |
| size | Long | 否 | 每页大小 |
| name | String | 否 | 模板名称 |
| type | String | 否 | 模板类型 |

**响应：** `PageDTO<PromptTemplateVO>`

---

### 3.2 获取详情

```http
GET /api/prompts/{id}
```

**响应：** `PromptTemplateVO`

---

### 3.3 新增

```http
POST /api/prompts
```

**请求体：** `PromptTemplateSaveDTO`
```json
{
  "name": "安全审查",
  "type": "security",
  "content": "请检查以下代码的安全问题...",
  "description": "用于安全漏洞检查",
  "language": null
}
```

**响应：** `Long`

---

### 3.4 修改

```http
PUT /api/prompts/{id}
```

**请求体：** `PromptTemplateUpdateDTO`

**响应：** `Boolean`

---

### 3.5 删除

```http
DELETE /api/prompts/{id}
```

**响应：** `Boolean`

---

### 3.6 根据类型获取列表

```http
GET /api/prompts/type/{type}
```

**路径参数：**
| 参数 | 类型 | 必填 | 说明 |
|------|------|------|------|
| type | String | 是 | 模板类型：security/performance/style/bug/custom |

**响应：** `List<PromptTemplateVO>`

---

## 4. 仓库 Prompt 依赖图

### 4.1 保存依赖图

```http
POST /api/repositories/{repositoryId}/prompt-graph
```

**路径参数：**
| 参数 | 类型 | 必填 | 说明 |
|------|------|------|------|
| repositoryId | Long | 是 | 仓库ID |

**请求体：** `List<PromptEdgeDTO>`
```json
[
  {
    "fromPromptId": 1,
    "toPromptId": 2,
    "nodeType": 0
  },
  {
    "fromPromptId": 1,
    "toPromptId": 3,
    "nodeType": 0
  },
  {
    "fromPromptId": 3,
    "toPromptId": 4,
    "nodeType": 1
  },
  {
    "fromPromptId": 2,
    "toPromptId": 5,
    "nodeType": 1
  },
  {
    "fromPromptId": 4,
    "toPromptId": 5,
    "nodeType": 1
  },
  {
    "fromPromptId": 5,
    "toPromptId": null,
    "nodeType": 2
  }
]
```

**nodeType 说明：**
| 值 | 含义 |
|----|------|
| 0 | 入口节点（ENTRY） |
| 1 | 中间节点（NORMAL） |
| 2 | 结束节点（EXIT） |

**响应：** 无

---

### 4.2 获取依赖图

```http
GET /api/repositories/{repositoryId}/prompt-graph
```

**响应：** `List<RepositoryPromptVO>`
```json
[
  {
    "id": 1,
    "repositoryId": 100,
    "fromPromptId": 1,
    "fromPrompt": { "id": 1, "name": "模板A", ... },
    "toPromptId": 2,
    "toPrompt": { "id": 2, "name": "模板B", ... },
    "nodeType": 0,
    "nodeTypeDesc": "入口",
    "enabled": true
  }
]
```

---

### 4.3 获取入口模板

```http
GET /api/repositories/{repositoryId}/prompt-graph/entry
```

**响应：** `List<PromptTemplateVO>`

---

### 4.4 获取后置模板

```http
GET /api/repositories/{repositoryId}/prompt-graph/{promptId}/next
```

**路径参数：**
| 参数 | 类型 | 必填 | 说明 |
|------|------|------|------|
| repositoryId | Long | 是 | 仓库ID |
| promptId | Long | 是 | 当前模板ID |

**响应：** `List<PromptTemplateVO>`

---

### 4.5 删除依赖图

```http
DELETE /api/repositories/{repositoryId}/prompt-graph
```

**响应：** 无

---

## 数据结构

### PageDTO

```json
{
  "current": 1,
  "size": 10,
  "total": 100,
  "records": []
}
```

### AiModelVO

```json
{
  "id": 1,
  "name": "GPT-4",
  "provider": "openai",
  "modelName": "gpt-4",
  "baseUrl": "https://api.openai.com/v1",
  "maxTokens": 4096,
  "temperature": 0.7,
  "isDefault": true,
  "createTime": "2024-01-01T00:00:00"
}
```

### RepositoryVO

```json
{
  "id": 1,
  "name": "my-project",
  "platform": "gitlab",
  "projectId": "12345",
  "enabled": true,
  "aiModelId": 1,
  "aiModel": { ... },
  "createTime": "2024-01-01T00:00:00"
}
```

### PromptTemplateVO

```json
{
  "id": 1,
  "name": "安全审查",
  "type": "security",
  "content": "...",
  "description": "用于安全漏洞检查",
  "language": null,
  "isSystem": false,
  "createTime": "2024-01-01T00:00:00"
}
```

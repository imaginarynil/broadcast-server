import { Flex, Space, Typography } from "antd";
import { MESSAGE_TYPE } from "./enum";
import { ChatMessage } from "./interface";

const { Text } = Typography;

interface Props {
  messages: ChatMessage[];
}

function ChatArea({ messages }: Props) {
  return (
    <Space
      orientation="vertical"
      style={{ width: "100%", height: "300px", overflow: "auto" }}
    >
      {messages.map((message, i) => {
        if (message.type === MESSAGE_TYPE.CHATTING) {
          return (
            <Flex key={i} orientation="vertical">
              <Text>{message.username}</Text>
              <Text>{message.content}</Text>
            </Flex>
          );
        } else {
          return <Text key={i}>{message.content}</Text>;
        }
      })}
    </Space>
  );
}

export default ChatArea;

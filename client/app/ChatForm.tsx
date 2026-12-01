import { Button, Input, Space } from "antd";
import { FormEvent, SubmitEvent, useState } from "react";

interface Props {
  handleSendMessage: (message: string) => void;
}

function ChatForm({ handleSendMessage }: Props) {
  const handleSubmit = (formData: FormData) => {
    const message = formData.get("message");
    if (message) {
      handleSendMessage(String(message));
    }
  };

  return (
    <form action={handleSubmit}>
      <Space>
        <Input
          style={{ maxWidth: "200px", width: "100%" }}
          name="message"
          placeholder="Type your message here..."
        />
        <Button type="primary" htmlType="submit">
          Send
        </Button>
      </Space>
    </form>
  );
}

export default ChatForm;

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
      <Space.Compact style={{ width: "100%" }}>
        <Input name="message" placeholder="Type your message here..." />
        <Button type="primary" htmlType="submit">
          Send
        </Button>
      </Space.Compact>
    </form>
  );
}

export default ChatForm;

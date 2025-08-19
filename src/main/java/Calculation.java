public class Calculation {

    public void check_format_text(String[] format_text) {
      if (format_text.length > 5) {
        throw new RuntimeException("Неверный формат данных!");
      }
      for (int i = 0; i < format_text.length; i++) {
        if (i % 2 == 0) {
          if (!isInteger(format_text[i]) || isIntegerMoreThanTen(format_text[i])) {
            throw new RuntimeException("Неверный формат данных!");
          }
        }
        else {
          if (!isOperator(format_text[i])) {
            throw new RuntimeException("Неверный формат данных!");
          }
        }
      }
    }

    public boolean isInteger(String str) {
      try {
        Integer.parseInt(str);
        return true; 
      }
      catch (NumberFormatException e) {
         return false;
      }
    }

  public boolean isIntegerMoreThanTen(String str) {
    try {
      Integer.parseInt(str);
      if (Integer.parseInt(str) > 10) {
        return true;
      }
      else {
        return false;
      }
    }
    catch (NumberFormatException e) {
       return false;
    }
  }

   public boolean isOperator(String str) {
    try {
      if (str.equals("+") || str.equals("-") || str.equals("*") || str.equals("/")) {
        return true; 
      }
      else {
        return false;
      }
    }
    catch (NumberFormatException e) {
       return false;
    }
  }

  
    
    public int calculate(String[] format_text) {

    int result = 0;

    int part = 0;

    int first_operation = 0;
    int second_operation = 0;

    Object[] new_format_text = new Object[format_text.length];

    for (int i = 0; i < format_text.length; i++) {
       new_format_text[i] = format_text[i];
    }

    for (int i = 0; i < format_text.length; i++) {
      if (i % 2 == 0) {
        new_format_text[i] = Integer.parseInt(format_text[i]);
      }
    }

    if (new_format_text.length == 3) {
      first_operation = 1;

      if (new_format_text[first_operation].equals("+")) {
        result = (Integer) new_format_text[first_operation - 1] + (Integer) new_format_text[first_operation + 1];
      }
      else if (new_format_text[first_operation].equals("-")) {
        result = (Integer) new_format_text[first_operation - 1] - (Integer) new_format_text[first_operation + 1];
      }
      else if (new_format_text[first_operation].equals("*")) {
        result = (Integer) new_format_text[first_operation - 1] * (Integer) new_format_text[first_operation + 1];
      }
      else if (new_format_text[first_operation].equals("/")) {
        result = (Integer) new_format_text[first_operation - 1] / (Integer) new_format_text[first_operation + 1];
      }
    }
    else {
    for (int i = 0; i < new_format_text.length; i++) {
        if (i % 2 != 0) {
          if (new_format_text[i].equals("*") || new_format_text[i].equals("/")) {
            first_operation = i;
            break;
          }
        }
    }
    if (first_operation == 0) {
      first_operation = 1;
      second_operation = 3;
    }
    else if (first_operation == 1) {
      second_operation = 3;
    }
    else {
      second_operation = 1;
    }
    }

      if (new_format_text[first_operation].equals("+")) {
        part = (Integer) new_format_text[first_operation - 1] + (Integer) new_format_text[first_operation + 1];
      }
      else if (new_format_text[first_operation].equals("-")) {
          part = (Integer) new_format_text[first_operation - 1] - (Integer) new_format_text[first_operation + 1];
      }
      else if (new_format_text[first_operation].equals("*")) {
          part = (Integer) new_format_text[first_operation - 1] * (Integer) new_format_text[first_operation + 1];
      }
      else if (new_format_text[first_operation].equals("/")) {
          part = (Integer) new_format_text[first_operation - 1] / (Integer) new_format_text[first_operation + 1];
      }

    if (first_operation > second_operation){
    if (new_format_text[second_operation].equals("+")) {
      result = (Integer) new_format_text[second_operation - 1] + part;
    }
    else if (new_format_text[second_operation].equals("-")) {
          result = (Integer) new_format_text[second_operation - 1] - part;
    }
    else if (new_format_text[second_operation].equals("*")) {
        result = (Integer) new_format_text[second_operation - 1] * part;
    }
    else if (new_format_text[second_operation].equals("/")) {
        result = (Integer) new_format_text[second_operation - 1] / part;
    }
    }
    else {
      if (new_format_text[second_operation].equals("+")) {
        result = part + (Integer) new_format_text[second_operation + 1];
      }
      else if (new_format_text[second_operation].equals("-")) {
        result = part - (Integer) new_format_text[second_operation + 1];
      }
      else if (new_format_text[second_operation].equals("*")) {
        result = part * (Integer) new_format_text[second_operation + 1];
      }
      else if (new_format_text[second_operation].equals("/")) {
        result = part / (Integer) new_format_text[second_operation + 1];
      }
    }

      return result; 
    }
}
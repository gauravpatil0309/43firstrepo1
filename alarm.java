import time
from datetime import datetime
import os

def set_alarm(alarm_time):
    print(f"Alarm set for {alarm_time}")
    
    while True:
        current_time = datetime.now().strftime("%H:%M:%S")
        print(f"Current time: {current_time}", end="\r")
        
        if current_time == alarm_time:
            print("\nWake up! Alarm ringing!")
            
            # Play sound (works on Windows)
            try:
                import winsound
                winsound.Beep(1000, 1000)  # frequency, duration
            except:
                # Fallback for other OS
                os.system("echo \a")
            
            break
        
        time.sleep(1)

# Input alarm time in HH:MM:SS format
alarm_time = input("Enter alarm time (HH:MM:SS): ")
set_alarm(alarm_time)

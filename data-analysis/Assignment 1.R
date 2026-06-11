# Load required libraries
library(ggplot2)

# Create data frame
data <- data.frame(
  Age = c(20, 32, 48, 60, 70, 25, 38, 52, 65, 30, 42, 55, 15, 28, 45, 58, 22, 35, 50, 75),
  Reaction_Time = c(310, 290, 420, 480, 550, 320, 380, 430, 530, 300, 400, 500, 330, 370, 450, 520, 340, 390, 460, 580),
  Physical_Fitness = c(80, 85, 75, 70, 65, 85, 78, 72, 68, 88, 77, 70, 90, 82, 73, 68, 87, 80, 75, 65),
  Depression_Level = c(2.5, 2.2, 3, 3.5, 4, 2.3, 2.8, 3.2, 3.8, 2.4, 2.9, 3.3, 2, 2.7, 3.1, 3.6, 2.6, 2.7, 3.5, 4.2),
  Learning_Ability = c(90, 95, 85, 80, 75, 92, 87, 83, 78, 94, 88, 82, 96, 89, 84, 79, 93, 86, 81, 70)
)

# Calculate mean reaction time
mean_reaction_time <- mean(data$Reaction_Time)
print(mean_reaction_time)

# Calculate 70th percentile of reaction time
percentile_70 <- quantile(data$Reaction_Time, 0.7)
print(percentile_70)

# Generate Q-Q plot
qplot(qnorm(ppoints(nrow(data))), data$Reaction_Time, xlab = "x value", ylab = "Reaction Time", main = "Q-Q Plot", col = "blue")

# Add a line to the Q-Q plot
qplot(qnorm(ppoints(nrow(data))), data$Reaction_Time, xlab = "x value", ylab = "Reaction Time", main = "Q-Q Plot", col = "blue") +
  geom_abline(intercept = 0, slope = 1, color = "red")

# Generate scatter plot of residuals
model <- lm(Reaction_Time ~ 1, data = data)
residuals <- data$Reaction_Time - model$fitted
qplot(model$fitted, residuals, xlab = "Fitted Values", ylab = "Residuals", main = "Scatter Plot of Residuals", col = "blue")

# Generate scatter plot of physical fitness vs reaction time
qplot(data$Physical_Fitness, data$Reaction_Time, xlab = "Physical Fitness", ylab = "Reaction Time", main = "Scatter Plot: Physical Fitness vs Reaction Time", col = "blue")

# Calculate correlation coefficient
correlation_coefficient <- cor(data$Physical_Fitness, data$Reaction_Time)
print(correlation_coefficient)

# Generate scatter plot of depression level vs reaction time
qplot(data$Depression_Level, data$Reaction_Time, xlab = "Depression Level", ylab = "Reaction Time", main = "Scatter Plot: Depression Level vs Reaction Time", col = "blue")

# Calculate correlation coefficient
correlation_coefficient <- cor(data$Depression_Level, data$Reaction_Time)
print(correlation_coefficient)

# Generate scatter plot of learning ability vs reaction time
qplot(data$Learning_Ability, data$Reaction_Time, xlab = "Learning Ability", ylab = "Reaction Time", main = "Scatter Plot: Learning Ability vs Reaction Time", col = "blue")

# Calculate correlation coefficient
correlation_coefficient <- cor(data$Learning_Ability, data$Reaction_Time)
print(correlation_coefficient)
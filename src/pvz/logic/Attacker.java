package pvz.logic;

import utils.Position;

public enum Attacker {

	PLANT {
		@Override
		public boolean attack(GameWorld game, Position pos, int damage) {
			return game.plantAttack(pos, damage);
		}
	},
	ZOMBIE {
		@Override
		public boolean attack(GameWorld game, Position pos, int damage) {
			return game.zombieAttack(pos, damage);
		}
	},
	EXPLOSION {
		@Override
		public boolean attack(GameWorld game, Position pos, int damage) {
			return game.explosionAttack(pos, damage);
		}
	};

	public abstract boolean attack(GameWorld game, Position pos, int damage);
}

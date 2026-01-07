import Category from "./Category";
import "../styles/recommentedCategories.css";
import homeIcon from "../assets/svg/home-vector-icon.svg";
import calendarIcon from "../assets/svg/calendar-icon.svg";
import searchIcon from "../assets/svg/search-vector-icon.svg";
import documentIcon from "../assets/svg/document-vector-icon.svg";
import packageIcon from "../assets/svg/package-vector-icon.svg";
import volleyballIcon from "../assets/svg/volleyball-icon.svg";
import giftIcon from "../assets/svg/gift-alt-icon.svg";
import planeIcon from "../assets/svg/plane-vector-icon.svg";

export default function RecommentedCategories() {
  return (
    <div className="recommentedCategories">
      <h4>Recommended Categories</h4>
      <section>
        <Category title="Home Help" imgLink={homeIcon} />
        <Category title="Schelude an appointment" imgLink={calendarIcon} />
        <Category title="Plan an event" imgLink={searchIcon} />
        <Category title="Get a passport" imgLink={documentIcon} />
        <Category title="Return a package" imgLink={packageIcon} />
        <Category title="Finds a kids activity" imgLink={volleyballIcon} />
        <Category title="Send a gift" imgLink={giftIcon} />
        <Category title="Plan a trip" imgLink={planeIcon} />
      </section>
    </div>
  );
}
